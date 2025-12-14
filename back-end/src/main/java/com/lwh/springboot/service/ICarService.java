package com.lwh.springboot.service;

import com.lwh.springboot.pojo.entity.Car;
import com.lwh.springboot.util.PageInfo;


public interface ICarService {

    void deleteById(Integer id);

    void add(Car car);
    void deleteAll(Integer[] ids);

    Car selectById(Integer id);

    void update(Car car);

    PageInfo selectByPage(Integer pageNo, Integer pageSize,String carp,
                          Integer carid,Integer rent,Integer status);
}
