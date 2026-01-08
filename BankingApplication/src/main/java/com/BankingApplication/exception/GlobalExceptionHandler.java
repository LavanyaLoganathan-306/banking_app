package com.BankingApplication.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
    
     //handle specific exception -accountexception
@ExceptionHandler(accountException.class)
     public ResponseEntity<ErrorDetails> handleAccountException(accountException exception,
                                                                WebRequest  webRequest){
                                                              
                    ErrorDetails errorDetails = new ErrorDetails(
                        LocalDateTime.now(),
                        exception.getMessage(),
                        webRequest.getDescription(false),
                        "Account_not_found"
                    );                                             
                return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
                    
                }
     // handle generic exception

@ExceptionHandler(Exception.class)     
     public ResponseEntity<ErrorDetails> handleGenericException(Exception exception,
                                                              WebRequest webRequest){

        ErrorDetails errorDetails = new ErrorDetails(
            LocalDateTime.now(),
                   exception.getMessage(),
                   webRequest.getDescription(false),
                    "Internal_server_error"
        );

        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);                                                          
                                                              }
}      
