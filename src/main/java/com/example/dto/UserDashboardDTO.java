package com.example.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserDashboardDTO {

    private User user;
    private Address address;
    private List<Order> orders;
    private List<ServiceError> serviceErrors;
}
