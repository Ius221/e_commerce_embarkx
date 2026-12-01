package com.ecommerce.sb_ecom.common.exceptions;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ApiException extends RuntimeException {
    private static final String serialVersionUID = "";

    public ApiException(String message) {
        super(message);
    }
}
