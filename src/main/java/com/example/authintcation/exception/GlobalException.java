package com.example.authintcation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.authintcation.dto.ResponseDto;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(CommanException.class)
    public ResponseEntity<ResponseDto> handleNotFound(CommanException ex) {
        ResponseDto response = new ResponseDto();
        response.setStatus(false);
        response.setMessage(ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
    // general exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseDto> handleGlobalException(Exception ex){
        ResponseDto response=new ResponseDto();
        response.setStatus(false);
        response.setMessage(ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response); 
    }

}
