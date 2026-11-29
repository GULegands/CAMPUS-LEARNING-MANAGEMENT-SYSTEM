package com.edujar.exception;

public class CoursePlatformException extends Exception {
    public CoursePlatformException(String message) {
        super(message);
    }

    public CoursePlatformException(String message, Throwable cause) {
        super(message, cause);
    }
}