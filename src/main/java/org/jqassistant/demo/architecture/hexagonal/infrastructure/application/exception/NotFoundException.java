package org.jqassistant.demo.architecture.hexagonal.infrastructure.application.exception;

public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }

}
