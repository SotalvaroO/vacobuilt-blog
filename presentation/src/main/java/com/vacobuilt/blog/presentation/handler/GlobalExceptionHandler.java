package com.vacobuilt.blog.presentation.handler;

import com.vacobuilt.blog.domain.exception.NotFoundException;
import com.vacobuilt.blog.presentation.dto.ErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ResponseBody
    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorDto handleNotFoundException(NotFoundException ex) {
        return ErrorDto.builder()
                .code("404")
                .message(ex.getMessage())
                .build();
    }

}
