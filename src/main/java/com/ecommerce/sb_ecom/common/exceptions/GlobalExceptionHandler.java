package com.ecommerce.sb_ecom.common.exceptions;

import com.ecommerce.sb_ecom.modules.payload.responses.ApiExceptionResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> myMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        Map<String, String> response = new HashMap<>();
        System.out.println(e);
        response.put("Success", "false");
        response.put("Status Code", "422");
        e.getBindingResult().getAllErrors().forEach(err -> {
            String fieldName = ((FieldError) err).getField();
            String message = err.getDefaultMessage();
            response.put(fieldName, message);
        });
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(422));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiExceptionResponse> myResourceNotFoundException(
            ResourceNotFoundException e, HttpServletRequest request) {
        ApiExceptionResponse apiExceptionResponse = new ApiExceptionResponse();
        apiExceptionResponse.setStatus(false);
        apiExceptionResponse.setTimestamp(new Date());
        apiExceptionResponse.setMessage(e.getMessage());
        apiExceptionResponse.setStatusCode(404);
        apiExceptionResponse.setMethod(request.getMethod());
        apiExceptionResponse.setPath(request.getRequestURI());
        return new ResponseEntity<>(apiExceptionResponse, HttpStatusCode.valueOf(404));
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiExceptionResponse> myApiException(ApiException e, HttpServletRequest request) {
        ApiExceptionResponse apiExceptionResponse = new ApiExceptionResponse();
        apiExceptionResponse.setStatus(false);
        apiExceptionResponse.setTimestamp(new Date());
        apiExceptionResponse.setMessage(e.getMessage());
        apiExceptionResponse.setStatusCode(400);
        apiExceptionResponse.setMethod(request.getMethod());
        apiExceptionResponse.setPath(request.getRequestURI());
        return new ResponseEntity<>(apiExceptionResponse, HttpStatusCode.valueOf(400));
    }
}
