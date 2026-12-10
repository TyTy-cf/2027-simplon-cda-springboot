package fr.simplon.domedespuys.controller_advice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@ControllerAdvice
public class MaxUploadSizeExceededExceptionResponse {

    @ResponseBody
    @ResponseStatus(HttpStatus.CONTENT_TOO_LARGE)
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ExceptionResponse getResponse(MaxUploadSizeExceededException e) {
        return new ExceptionResponse(
            "Fichier trop volumineux (5 Mo maximum)",
            HttpStatus.CONTENT_TOO_LARGE.value(),
            HttpStatus.CONTENT_TOO_LARGE.name()
        );
    }

}
