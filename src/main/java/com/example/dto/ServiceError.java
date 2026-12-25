package com.example.dto;

import lombok.Data;

@Data
public class ServiceError {

    private String errorCode;
    private String serviceName;
    private String errorMessage;

    public ServiceError(String errorCode, String serviceName, String errorMessage) {
        this.errorCode = errorCode;
    }

}
