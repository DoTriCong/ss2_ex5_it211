package com.restaurant.ex5_ss2.exception;

public class NoWishLeftException extends RuntimeException {

    public NoWishLeftException(String message) {
        super(message);
    }
}