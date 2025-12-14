package com.lwh.springboot.mapper;

import com.lwh.springboot.pojo.vo.CarVO;
import com.lwh.springboot.pojo.entity.Car;
import org.apache.ibatis.annotations.Param;

import java.util.List;

// IUserDao
public interface CarMapper {


    void deleteById(Integer id);

    void add(Car car);

    Car selectById(Integer id);

    void update(Car car);
    void deleteAll(Integer[] ids);

    List<CarVO> selectByPage(int offset, Integer pageSize, @Param("carp") String carp,
                             Integer carid, Integer rent, Integer status);

    int selectTotalCount(String carp,
                         Integer carid,Integer rent,Integer status);
}
