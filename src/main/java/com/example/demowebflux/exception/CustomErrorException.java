package com.example.demowebflux.exception;

public class CustomErrorException extends RuntimeException {
    public CustomErrorException(String message) {super(message);};
}
