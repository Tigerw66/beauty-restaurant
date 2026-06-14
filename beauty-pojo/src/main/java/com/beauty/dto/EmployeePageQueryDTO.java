package com.beauty.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeePageQueryDTO implements Serializable {
    //员工姓名
    private String name;
    //页码
    private Integer page;
    //每页显示数量
    private Integer pageSize;
}
