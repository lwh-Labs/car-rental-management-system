package com.lwh.springboot.service;
import com.lwh.springboot.pojo.entity.Rent;
import com.lwh.springboot.util.PageInfo;

public interface IRentService {

    void deleteById(Integer id);

    void add(Rent rent);
    void deleteAll(Integer[] ids);

    Rent selectById(Integer id);

    void update(Rent rent);

    PageInfo selectByPage(Integer pageNo, Integer pageSize);
}
