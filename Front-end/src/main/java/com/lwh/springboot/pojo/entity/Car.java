package com.lwh.springboot.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

//实体类：和数据库中表一一对应
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Car {
    private Integer id;
    private String carp;
    private String carid;
    private String image;
    private int value;
    private int count;
    private int rent;
    private int deposit;
    private Integer status;
    private String content;
    private Integer deleted;
    private Date gmtCreate;
    private Date gmtModified;
}
