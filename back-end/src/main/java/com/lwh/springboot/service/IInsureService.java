package com.lwh.springboot.service;

import com.lwh.springboot.pojo.entity.Insure;
import com.lwh.springboot.util.PageInfo;

import java.util.List;


public interface IInsureService {

    List<Insure> selectAll();

    void deleteById(Integer id);

    void add(Insure insure);

    Insure selectById(Integer id);

    void update(Insure insure);

    PageInfo selectByPage(Integer pageNo, Integer pageSize);

    void deleteAll(Integer[] ids);
}
