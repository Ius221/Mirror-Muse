package com.example.ayush.project.MirrorAndMuse.common.responses;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonPropertyOrder({
        "requestId",
        "method",
        "message",
        "statusCode",
        "timestamp",
        "error"
})
public class ApiErrorResponse<T> {
    private String requestId;
    private String message;
    private String method;
    private Date timestamp = new Date();
    private Integer statusCode;
    private T error;
}
