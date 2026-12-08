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
        "message",
        "statusCode",
        "timestamp",
        "payload"
})
public class ApiResponse<T> {
    private String requestId;
    private String message;
    private Date timestamp = new Date();
    private Integer statusCode;
    private T payload;

    public ApiResponse(String requestId, Integer statusCode, String method, String message, T payload) {
        this.requestId = requestId;
        this.statusCode = statusCode;
        this.payload = payload;
        this.message = message;
    }
}