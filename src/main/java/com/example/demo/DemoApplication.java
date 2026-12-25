package com.example.demo;

import com.example.dto.Employee1;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.*;
import java.util.concurrent.*;

@SpringBootApplication
public class DemoApplication{

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        SpringApplication.run(DemoApplication.class, args);
    }
        public static List<Employee1> getEmployees(){
        List<Employee1> employees = new ArrayList<>();
        employees.add(new Employee1("Sarah", 2L, 23000L, "IT"));
        employees.add(new Employee1("Anbu", 4L, 53000L, "IT"));
        employees.add(new Employee1("Anbu", 4L, 53000L, "IT"));
        employees.add(new Employee1("John", 5L, 45000L, "HR"));
        employees.add(new Employee1("John", 6L, 38000L, "HR"));
        employees.add(new Employee1("Mary", 7L, 69000L, "Finance"));
        employees.add(new Employee1("David", 8L, 41000L, "Finance"));
        return employees;
    }
}
