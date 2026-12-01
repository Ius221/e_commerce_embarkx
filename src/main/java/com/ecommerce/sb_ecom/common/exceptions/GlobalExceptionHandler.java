package com.ecommerce.sb_ecom.common.exceptions;

import com.ecommerce.sb_ecom.common.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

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
    public ResponseEntity<ApiResponse> myResourceNotFoundException(
            ResourceNotFoundException e, HttpServletRequest request) {
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setRequestId(UUID.randomUUID().toString());
        apiResponse.setMessage(e.getMessage());
        apiResponse.setStatusCode(404);
        apiResponse.setMethod(request.getMethod());
        return new ResponseEntity<>(apiResponse, HttpStatusCode.valueOf(404));
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiResponse> myApiException(ApiException e, HttpServletRequest request) {
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setRequestId(UUID.randomUUID().toString());
        apiResponse.setMessage(e.getMessage());
        apiResponse.setStatusCode(400);
        apiResponse.setMethod(request.getMethod());
        return new ResponseEntity<>(apiResponse, HttpStatusCode.valueOf(400));
    }
}
