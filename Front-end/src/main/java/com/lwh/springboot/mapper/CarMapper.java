package com.lwh.springboot.mapper;

import com.lwh.springboot.pojo.entity.Car;

import java.util.List;

// IBlogDao
public interface CarMapper {

    List<Car> selectAll();

    Car selectById(Integer id);

}
