package com.ecommerce.sb_ecom.common.response;

import com.ecommerce.sb_ecom.common.annotation.ApiMessage;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.UUID;

@RestControllerAdvice
public class GlobalResponseHandler implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(
            MethodParameter returnType,
            Class<? extends HttpMessageConverter<?>> converterType
    ) {
        return true;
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
        if (body instanceof ApiResponse<?>) {
            return body;
        }

        String message = "Request successful";
        // Read custom annotation
        ApiMessage apiMessage =
                returnType.getMethodAnnotation(ApiMessage.class);

        if (apiMessage != null)
            message = apiMessage.value();

        int statusCode = 200;
        String statusHeader = response.getHeaders().getFirst("X-Status-Code");
        if (statusHeader != null) {
            try {
                statusCode = Integer.parseInt(statusHeader);
            } catch (NumberFormatException ignored) {
                // Keep the default status code.
            }
        }

        return new ApiResponse<>(
                UUID.randomUUID().toString(),
                statusCode,
                request.getMethod().name(),
                message.toString(),
                body
        );
    }
}
