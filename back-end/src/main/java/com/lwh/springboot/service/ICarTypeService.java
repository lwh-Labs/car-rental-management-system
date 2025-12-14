package com.lwh.springboot.service;

import com.lwh.springboot.pojo.entity.CarType;
import com.lwh.springboot.pojo.vo.CarTypeCountVO;
import com.lwh.springboot.util.PageInfo;

import java.util.List;

public interface ICarTypeService {
    void deleteById(Integer id);

    void add(CarType carType);
    void deleteAll(Integer[] ids);

    CarType selectById(Integer id);

    void update(CarType carType);

    PageInfo selectByPage(Integer pageNo, Integer pageSize);
    List<CarTypeCountVO> selectCarTypeCount();

    List<CarType> selectAll();

}
