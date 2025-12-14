package com.lwh.springboot.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsureType {
    private Integer id;
    private String name;
    private String address;
    private Integer phone1;
    private Integer phone2;
}
