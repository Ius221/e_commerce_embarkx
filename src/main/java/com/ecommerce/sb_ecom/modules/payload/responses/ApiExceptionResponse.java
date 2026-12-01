package com.ecommerce.sb_ecom.modules.payload.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ApiExceptionResponse {
    private String message;
    private boolean status;
    private Date timestamp;
    private Integer statusCode;
    private String method;
    private String path;
}