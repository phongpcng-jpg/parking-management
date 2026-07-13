package com.example.parking_management.exception;

import lombok.Getter;


@Getter
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

}