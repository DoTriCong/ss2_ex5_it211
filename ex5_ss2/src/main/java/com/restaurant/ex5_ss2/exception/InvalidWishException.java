package com.restaurant.ex5_ss2.exception;

public class InvalidWishException extends RuntimeException {

    public InvalidWishException(String message) {
        super(message);
    }
}