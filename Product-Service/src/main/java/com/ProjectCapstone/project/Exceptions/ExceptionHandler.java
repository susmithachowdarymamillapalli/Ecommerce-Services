package com.ProjectCapstone.project.Exceptions;

import com.ProjectCapstone.project.DTOs.ErrorDTO;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.RestController;

@ControllerAdvice
@RestController
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(NullPointerException.class)
    public ErrorDTO handleNullPointerException(){
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setStatus("FAILURE");
        errorDTO.setErrorMessage("Something went wrong");

        return errorDTO;
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(ProductNotFoundException.class)
    public ErrorDTO handleProductNotFoundException(ProductNotFoundException exception){
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setStatus("FAILURE");
        errorDTO.setErrorMessage(exception.getMessage());

        return errorDTO;
    }
}
