package com.example.dto;

public enum ErrorCode {

    USER_SERVICE_DOWN("USR-001"),
    ADDRESS_SERVICE_DOWN("ADR-001"),
    ORDER_SERVICE_TIMEOUT("ODR-001");

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
