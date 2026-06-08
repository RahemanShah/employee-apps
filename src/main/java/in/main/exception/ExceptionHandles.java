package in.main.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandles {

    @ExceptionHandler(ExceptionData.class)
    public ResponseEntity<String> pleaseHandle(ExceptionData ExceptionDataObj){
        String message = ExceptionDataObj.getMessage();
        return new ResponseEntity<String>(message, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
