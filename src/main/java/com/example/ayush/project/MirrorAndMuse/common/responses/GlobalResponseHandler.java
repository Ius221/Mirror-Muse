package com.example.ayush.project.MirrorAndMuse.common.responses;

import com.example.ayush.project.MirrorAndMuse.common.annotation.ApiMessage;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.UUID;

@RestControllerAdvice
public class GlobalResponseHandler
        implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(
            MethodParameter returnType,
            Class<? extends HttpMessageConverter<?>> converterType
    ) {
        // Let Spring handle String/void responses directly. Wrapping an object
        // in ApiResponse while StringHttpMessageConverter is active is invalid
        // and can cause an HTTP 500.
        return !StringHttpMessageConverter.class.isAssignableFrom(converterType);
    }

    @Override
    public Object beforeBodyWrite(
            Object body,
            MethodParameter returnType,
            MediaType selectedContentType,
            Class<? extends HttpMessageConverter<?>> selectedConverterType,
            ServerHttpRequest request,
            ServerHttpResponse response
    ) {

        // Avoid wrapping an already wrapped response
        if (body instanceof ApiResponse<?> || body instanceof ApiErrorResponse<?>) {
            return body;
        }

        // Don't wrap responses that must not contain a body
        if (response instanceof ServletServerHttpResponse servletResponse) {

            HttpServletResponse httpResponse =
                    servletResponse.getServletResponse();

            int statusCode = httpResponse.getStatus();

            if (statusCode == 204 || statusCode == 304) {
                return body;
            }

            Object payload = (body instanceof EmptyPayload) ? null : body;

            ApiMessage apiMessage = returnType.getMethodAnnotation(ApiMessage.class);
            String message = apiMessage != null ? apiMessage.value() : "Request successful";

            return new ApiResponse<>(
                    UUID.randomUUID().toString(),
                    statusCode,
                    request.getMethod().name(),
                    message,
                    payload
            );
        }

        return body;
    }
}
