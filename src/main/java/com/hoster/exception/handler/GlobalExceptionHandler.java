package com.hoster.exception.handler;

import com.hoster.dto.response.ApiResponse;
import com.hoster.exception.DuplicateResourceException;
import com.hoster.exception.ResourceNotFoundException;
import com.hoster.exception.UnauthorizedException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiResponse<String> handleNotFound(ResourceNotFoundException exception){
        return new ApiResponse<>(false, exception.getMessage(), null, LocalDateTime.now());
    }

    @ExceptionHandler(DuplicateResourceException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiResponse<String> handleDuplicate(DuplicateResourceException exception){
        return new ApiResponse<>(false, exception.getMessage(), null, LocalDateTime.now());
    }

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ApiResponse<String> handleUnauthorized(UnauthorizedException exception){
        return new ApiResponse<>(false, exception.getMessage(), null, LocalDateTime.now());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<String> handleValidation(MethodArgumentNotValidException exception){
        String error = exception
                .getBindingResult()
                .getFieldErrors()
                .stream().findFirst()
                .map(fieldError -> fieldError.getDefaultMessage())
                .orElse("Validation failed");

        return new ApiResponse<>(false, error, null, LocalDateTime.now());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<String> handleException(Exception exception){
        return new ApiResponse<>(false, exception.getMessage(), null, LocalDateTime.now());
    }
}
