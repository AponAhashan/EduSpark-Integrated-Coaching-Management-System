package com.eduspark.exception;

/** [OOP: Custom exception hierarchy] base class of all app errors. */
public class EduSparkException extends RuntimeException {
    public EduSparkException(String message) { super(message); }
}
