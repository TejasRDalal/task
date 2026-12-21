package com.taskmanager.task.controller;

import com.taskmanager.task.exception.RoleAlreadyExistsException;
import com.taskmanager.task.pojo.MessageResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(RoleAlreadyExistsException.class)
    public ResponseEntity<MessageResponse> handleRoleAlreadyExists(
            RoleAlreadyExistsException exception) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new MessageResponse(exception.getMessage()));
    }
}
