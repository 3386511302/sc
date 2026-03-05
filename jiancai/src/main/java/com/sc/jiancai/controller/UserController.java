package com.sc.jiancai.controller;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sc.jiancai.common.Result;
import com.sc.jiancai.entity.User;
import com.sc.jiancai.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    @GetMapping("/dis")
    public List<User> findAll() {
        return userService.list();
    }

    // 查询用户列表
    @GetMapping("/list")
    public Result list(@RequestParam Integer pageNo, @RequestParam Integer pageSize, @RequestParam(required = false) String name) {
        Page<User> page = new Page<>(pageNo, pageSize);
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        if (name != null) {
            wrapper.like("name", name);
        }
        IPage<User> result = userService.page(page, wrapper);
        return Result.success(result.getTotal(), result.getRecords());
    }
    @PostMapping("/listP")
    public Result listP(@RequestBody User user) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        if (StringUtils.isNotBlank(user.getName())) {
            wrapper.like("name", user.getName());
        }
        List<User> list = userService.list(wrapper);

        return Result.success((long)list.size(),userService.list(wrapper));
    }
    // 新增或修改用户
    @PostMapping("/saveOrMod")
    public Result saveOrMod(@RequestBody User user) {
        userService.saveOrUpdate(user);
        return Result.success();
    }

    // 删除用户
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        userService.removeById(id);
        return Result.success();
    }

}