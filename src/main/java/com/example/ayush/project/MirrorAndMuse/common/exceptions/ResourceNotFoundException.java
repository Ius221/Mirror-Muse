package com.example.ayush.project.MirrorAndMuse.common.exceptions;


public class ResourceNotFoundException extends RuntimeException{
    String resourceName;
    String field;

    public ResourceNotFoundException(String resourceName, String field) {
        super(String.format("%s not found with given %s", resourceName, field));
        this.resourceName = resourceName;
        this.field = field;
    }

    public ResourceNotFoundException() {
    }
}
