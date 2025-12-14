package com.lwh.springboot.pojo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsureVO {
    private Integer id;
    private String name;
    private String carid;
    private Date start;
    private Integer end;
    private Integer money;
    private String typeid;
    private String typename;
}