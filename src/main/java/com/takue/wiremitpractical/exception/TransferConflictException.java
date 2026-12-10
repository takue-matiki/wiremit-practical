package com.takue.wiremitpractical.exception;


public class TransferConflictException
        extends RuntimeException {

    public TransferConflictException(String message) {
        super(message);
    }
}

