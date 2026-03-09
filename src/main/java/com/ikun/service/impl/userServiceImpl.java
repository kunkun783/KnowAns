package com.ikun.service.impl;

import com.alibaba.druid.util.StringUtils;
import com.ikun.mapper.userMapper;
import com.ikun.pojo.User;
import com.ikun.service.userService;
import com.ikun.util.JwtHelper;
import com.ikun.util.MD5Util;
import com.ikun.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class userServiceImpl implements userService {

    @Autowired
    private userMapper userMapper;

    @Autowired
    private JwtHelper jwtHelper;

    @Override
    public Result login(User user) {
        User loginUser = userMapper.getUserByAccount(user.getAccount());

        if(loginUser == null){
            return Result.error("用户不存在");
        }

        if(!StringUtils.isEmpty(user.getPassword()) &&
                MD5Util.encrypt(user.getPassword()).equals(loginUser.getPassword())){
            return Result.success(jwtHelper.createToken(Long.valueOf(loginUser.getId())));
        }
        return Result.error("密码错误");
    }

    @Override
    public Result getUserInfo(String token) {
        boolean expiration = jwtHelper.isExpiration(token);
        if(expiration){
            return Result.error("登录超时");
        }

        int id = jwtHelper.getUserId(token).intValue();
        User user = userMapper.getUserById(id);
        return Result.success(user);
    }

    @Override
    @Transactional
    public Result regist(User user) {
        if(userMapper.getUserByAccount(user.getAccount()) != null){
            return Result.error("用户已存在");
        }

        user.setPassword(MD5Util.encrypt(user.getPassword()));
        userMapper.addUser(user);
        return Result.success();
    }
}
