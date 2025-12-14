package com.lwh.springboot.mapper;

import com.lwh.springboot.pojo.entity.Rent;

import java.util.List;

// IUserDao
public interface RentMapper {

    void deleteById(Integer id);

    void add(Rent rent);

    Rent selectById(Integer id);

    void update(Rent rent);
    void deleteAll(Integer[] ids);

    List<Rent> selectByPage(int offset, Integer pageSize);

    int selectTotalCount();
}
