package kh.edu.com.e1week3restapi.exeption.handller;

import org.springframework.beans.factory.parsing.Problem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    //@ResponseStatus(HttpStatus.BAD_REQUEST)

    public ResponseEntity<ProblemDetail> handle(ResponseStatusException ex){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                ex.getStatusCode(),
                ex.getReason()
        );

        return  ResponseEntity
                .status(ex.getStatusCode())
                .body(problemDetail);
    }



}
