package com.ikun.controller;

import com.ikun.pojo.User;
import com.ikun.service.userService;
import com.ikun.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("user")
@RestController
public class userController {

    @Autowired
    private userService userService;

    @RequestMapping("login")
    public Result login(@RequestBody User user) {
        return userService.login(user);
    }

    @RequestMapping("getUserInfo")
    public Result getUserInfo(@RequestHeader String token) {
        return userService.getUserInfo(token);
    }

    @RequestMapping("regist")
    public Result regist(@RequestBody User user) {
        return userService.regist(user);
    }
}
