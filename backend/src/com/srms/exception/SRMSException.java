package com.srms.exception;

public class SRMSException extends RuntimeException {

    public SRMSException(String message){
        super(message);
    }

    public SRMSException(String message,Throwable cause){
        super(message,cause);
    }
}