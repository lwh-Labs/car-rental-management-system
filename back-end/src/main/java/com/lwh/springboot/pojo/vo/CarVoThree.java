package com.lwh.springboot.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarVoThree {
    private Integer id;
    private String carp;
    private Integer carid;
    private String typeName;
    private String image;
    private int value;
    private int count;
    private String rent;
    private int deposit;
    private Integer status;
    private String content;
    private Integer deleted;
    private Date gmtCreate;
    private Date gmtModified;
}
