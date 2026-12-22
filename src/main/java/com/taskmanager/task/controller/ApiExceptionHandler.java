package com.taskmanager.task.controller;

import com.taskmanager.task.exception.RoleException;
import com.taskmanager.task.pojo.MessageResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(RoleException.class)
    public ResponseEntity<MessageResponse> handleRoleAlreadyExists(
            RoleException exception) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new MessageResponse(exception.getMessage()));
    }
}
