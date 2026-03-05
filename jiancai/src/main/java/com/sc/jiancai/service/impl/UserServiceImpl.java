package com.sc.jiancai.service.impl;

import com.sc.jiancai.entity.User;
import com.sc.jiancai.mapper.UserMapper;
import com.sc.jiancai.service.UserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author sc
 * @since 2026-02-28
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

}
