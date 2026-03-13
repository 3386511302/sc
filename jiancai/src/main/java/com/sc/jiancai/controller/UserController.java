package com.sc.jiancai.controller;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sc.jiancai.common.QueryPageParam;
import com.sc.jiancai.common.Result;
import com.sc.jiancai.entity.User;
import com.sc.jiancai.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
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
    @PostMapping("/listPage")
    public Result list(@RequestBody QueryPageParam queryPageParam) {
        Page<User> page = new Page<>(queryPageParam.getPageNo(), queryPageParam.getPageSize());
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        HashMap param = queryPageParam.getParam();
        String name = (String)param.get("name");
        if (StringUtils.isNotBlank(name)) {
            wrapper.like("name", name);
        }
        Integer sex = null;
        if (param.get("sex") != null && !param.get("sex").toString().trim().isEmpty()) {
            try {
                sex = Integer.valueOf(param.get("sex").toString());
            } catch (NumberFormatException e) {}
        }
        if (sex != null) {
            wrapper.eq("sex", sex);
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
    @GetMapping("/findByNo")
    public Result findByNo(@RequestParam String no) {
        User user = userService.getOne(new QueryWrapper<User>().eq("no", no));
        if (user == null) {
            return Result.success();
        }
        else {
            return Result.error("账号已经存在");
        }
    }

    // 删除用户
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        userService.removeById(id);
        return Result.success();
    }

    @PostMapping("/login")
    public Result login(@RequestBody User user){

        if(user.getNo() == null || user.getPassword() == null){
            return Result.error("请输入账号和密码");
        }
        User dbUser = userService.getOne(new QueryWrapper<User>()
                .eq("no", user.getNo())
        );
        if(dbUser == null){
            return Result.error("账号不存在");
        }
        if(!dbUser.getPassword().trim().equals(user.getPassword().trim())){
            return Result.error("密码错误");
        }

        return Result.success(dbUser);
    }

}