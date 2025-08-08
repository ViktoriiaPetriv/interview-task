package org.proj.interviewtask.exceptions;

import org.proj.interviewtask.dtos.ResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseDto handleInvalidArgument(MethodArgumentNotValidException ex) {
        String messages = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));

        return new ResponseDto(
                HttpStatus.BAD_REQUEST.name(),
                HttpStatus.BAD_REQUEST.value(),
                messages
        );
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(NotFoundException.class)
    public ResponseDto handleNotFoundException(NotFoundException ex){
        return new ResponseDto(
                HttpStatus.NOT_FOUND.name(),
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage()
        );
    }


    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(UniqueValueException.class)
    public ResponseDto handleUniqueValueException(UniqueValueException ex){
        return new ResponseDto(
                HttpStatus.CONFLICT.name(),
                HttpStatus.CONFLICT.value(),
                ex.getMessage()
        );
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(NoDataChangedException.class)
    public ResponseDto handleNoDataChangedException(NoDataChangedException ex){
        return new ResponseDto(
                HttpStatus.BAD_REQUEST.name(),
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage()
        );
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(IncompatiblePreyException.class)
    public ResponseDto handleIncompatiblePreyException(IncompatiblePreyException ex){
        return new ResponseDto(
                HttpStatus.BAD_REQUEST.name(),
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage()
        );
    }

    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(EntityAlreadyExistsException.class)
    public ResponseDto handleEntityAlreadyExistsException(EntityAlreadyExistsException ex){
        return new ResponseDto(
                HttpStatus.CONFLICT.name(),
                HttpStatus.CONFLICT.value(),
                ex.getMessage()
        );
    }
}
