package com.lwh.springboot.service;

import com.lwh.springboot.pojo.entity.User;
import com.lwh.springboot.util.PageInfo;

import java.util.List;

public interface IUserService {
    List<User> selectAll();

    void deleteById(Integer id);

    void add(User user);

    User selectById(Integer id);

    void update(User user);

    User login(String name, String password);

    PageInfo selectByPage(Integer pageNo, Integer pageSize, String name, String phone, Integer status);

    void deleteAll(Integer[] ids);

    PageInfo selectByPageById(Integer pageNo, Integer pageSize, Integer id);

    boolean regist(User user);
}
