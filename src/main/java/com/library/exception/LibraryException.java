package com.library.exception;

public abstract class LibraryException extends RuntimeException {

    public LibraryException(String message) {
        super(message);
    }
}
