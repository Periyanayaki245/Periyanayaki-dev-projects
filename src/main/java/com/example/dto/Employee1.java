package com.example.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class Employee1 {

    public String name;
    public Long id;
    public Long salary;
    public String dept;

    public Employee1(String name, Long id, Long salary, String dept) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.dept = dept;
    }

}
