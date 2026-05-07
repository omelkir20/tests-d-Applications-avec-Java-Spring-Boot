package com.hotel.reservation.exception;

public class EmploiNotFoundException extends RuntimeException {

    public EmploiNotFoundException(String message) {
        super(message);
    }
}