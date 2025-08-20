package com.marciocoelho.desafiocrudclientes.service.exceptions;


public class DatabaseException extends RuntimeException {

    public DatabaseException(String message) {
        super(message);
    }
}