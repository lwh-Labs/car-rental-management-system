package com.lwh.springboot.mapper;

import com.lwh.springboot.pojo.entity.InsureType;
import com.lwh.springboot.pojo.vo.InsureTypeCountVO;

import java.util.List;

public interface InsureTypeMapper {
    List<InsureType> selectAll();

    void deleteById(Integer id);

    void add(InsureType insureType);

    InsureType selectById(Integer id);

    void update(InsureType insureType);

    List<InsureType> selectByPage(int offset, Integer pageSize);

    int selectTotalCount();

    void deleteAll(Integer[] ids);

    List<InsureTypeCountVO> selectInsureTypeCount();
}