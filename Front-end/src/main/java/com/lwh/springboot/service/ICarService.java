package com.lwh.springboot.service;

import com.lwh.springboot.pojo.entity.Car;

import java.util.List;

public interface ICarService {
    List<Car> selectAll();

    Car selectById(Integer id);
}

