package com.example.organizers.exception;

@SuppressWarnings("unused")
public class ConflictException extends RuntimeException {
    public ConflictException(String message) { super(message); }
}
