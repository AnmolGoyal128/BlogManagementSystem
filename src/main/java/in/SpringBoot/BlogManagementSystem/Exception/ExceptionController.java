package in.SpringBoot.BlogManagementSystem.Exception;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestController
@ControllerAdvice
@RestControllerAdvice
@Slf4j
public class ExceptionController {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiExceptionHandler> handleException(Exception ex){

        log.error("Caught exception",ex);
        ApiExceptionHandler error = ApiExceptionHandler.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("An unexpected error occurred")
                .build();
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiExceptionHandler> handleIllegalException(IllegalArgumentException ex){

       ApiExceptionHandler error =  ApiExceptionHandler.builder()
               .status(HttpStatus.BAD_REQUEST.value())
               .message(ex.getMessage())
               .build();
       return  new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiExceptionHandler> handleIllegalException(IllegalStateException ex){

        ApiExceptionHandler error =  ApiExceptionHandler.builder()
                .status(HttpStatus.CONFLICT.value())
                .message(ex.getMessage())
                .build();
        return  new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiExceptionHandler> handleEntityNotFoundException(EntityNotFoundException ex){

        ApiExceptionHandler error =  ApiExceptionHandler.builder()
                .status(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .build();
        return  new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
