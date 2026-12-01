package com.ecommerce.sb_ecom.common.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ApiMessage {
    String value() default "Request successful";
}
