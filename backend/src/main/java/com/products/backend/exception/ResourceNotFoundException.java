package com.products.backend.exception;
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String r, Long id){
        super("No se encontró " + r + " con ID: " + id);
    }
}