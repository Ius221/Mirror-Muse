package com.example.ayush.project.MirrorAndMuse.common.exceptions;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ApiException extends RuntimeException {
    private static final String serialVersionUID = "";

    public ApiException(String message) {
        super(message);
    }
}
