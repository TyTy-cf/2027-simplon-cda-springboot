package fr.simplon.domedespuys.controller_advice;

import fr.simplon.domedespuys.exception.InvalidFileException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class InvalidFileExceptionResponse {

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(InvalidFileException.class)
    public ExceptionResponse getResponse(InvalidFileException e) {
        return new ExceptionResponse(
            e.getMessage(),
            HttpStatus.BAD_REQUEST.value(),
            HttpStatus.BAD_REQUEST.name()
        );
    }

}
