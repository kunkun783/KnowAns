package com.ikun.service;

import com.ikun.pojo.User;
import com.ikun.util.Result;

public interface userService {
    Result login(User user);

    Result getUserInfo(String token);

    Result regist(User user);
}
