package com.lwh.springboot.service.impl;

import com.lwh.springboot.service.IUserService;
import com.lwh.springboot.mapper.UserMapper;
import com.lwh.springboot.pojo.entity.User;
import com.lwh.springboot.util.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// Alt+Enter:快速修复一些错误
@Service
public class UserServiceImpl implements IUserService {
    @Autowired
    private UserMapper userMapper;

    //业务
    @Override
    public List<User> selectAll() {
        List<User> list = userMapper.selectAll();
        for (User user : list) {
            user.setName("situ-" + user.getName());
        }
        return list;
    }

    @Override
    public void deleteById(Integer id) {
        userMapper.deleteById(id);
    }

    @Override
    public void add(User user) {
        userMapper.add(user);
    }

    @Override
    public User selectById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public void update(User user) {
        userMapper.update(user);
    }

    @Override
    public User login(String name, String password) {
        return userMapper.login(name, password);
    }

    // totalCount:101
    // pageSize:10
    @Override
    public PageInfo selectByPage(Integer pageNo, Integer pageSize, String name, String phone, Integer status) {
        // limit
        int offset = (pageNo - 1) * pageSize;
        //查找当前也数据
        List<User> list = userMapper.selectByPage(offset, pageSize, name, phone, status);
        //查找总的数量，目的是为了算总的页数totalPage
        int totalCount = userMapper.selectTotalCount(name, phone, status);
        int totalPage = (int)Math.ceil((double) totalCount / pageSize);

        return new PageInfo<User>(list, totalPage, pageNo, pageSize);
    }
    @Override
    public PageInfo selectByPageById(Integer pageNo, Integer pageSize,Integer id) {
        // limit
        int offset = (pageNo - 1) * pageSize;
        //查找当前也数据
        List<User> list = userMapper.selectByPageById(offset, pageSize,id);
        //查找总的数量，目的是为了算总的页数totalPage
        int totalCount = userMapper.selectTotalCountById(id);
        int totalPage = (int)Math.ceil((double) totalCount / pageSize);

        return new PageInfo<User>(list, totalPage, pageNo, pageSize);
    }

    @Override
    public boolean regist(User user) {
        return userMapper.regist(user);
    }

    @Override
    public void deleteAll(Integer[] ids) {
        userMapper.deleteAll(ids);
    }
}
