package com.ikun.mapper;

import com.ikun.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface userMapper {

    @Select("select * from user where account=#{account}")
    User getUserByAccount(String account);

    @Select("select * from user where id=#{id}")
    User getUserById(int id);

    @Insert("insert into user(account,username,password) values(#{account},#{username},#{password})")
    void addUser(User user);
}
