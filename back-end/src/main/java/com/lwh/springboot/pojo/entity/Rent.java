package com.lwh.springboot.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Rent {
    private Integer id;
    private String carp;
    private String carid;
    private String name;
    private String start;
    private String endl;
    private Integer post;
    private Integer status;
    private Integer deleted;
    private Date gmtCreate;
    private Date gmtModified;
}
