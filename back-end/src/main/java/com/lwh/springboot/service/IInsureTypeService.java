package com.lwh.springboot.service;

import com.lwh.springboot.pojo.entity.InsureType;
import com.lwh.springboot.pojo.vo.InsureTypeCountVO;
import com.lwh.springboot.util.PageInfo;

import java.util.List;

public interface IInsureTypeService {
    List<InsureType> selectAll();

    void deleteById(Integer id);

    void add(InsureType insureType);

    InsureType selectById(Integer id);

    void update(InsureType insureType);

    PageInfo selectByPage(Integer pageNo, Integer pageSize);

    void deleteAll(Integer[] ids);

    List<InsureTypeCountVO> selectInsureTypeCount();
}
