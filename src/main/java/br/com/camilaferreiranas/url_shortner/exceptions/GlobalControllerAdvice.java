package br.com.camilaferreiranas.url_shortner.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalControllerAdvice {


    @ExceptionHandler(UrlNotFoundException.class)
    public ResponseEntity<String> notFoundException(UrlNotFoundException ex) {
        return ResponseEntity.badRequest()
                .body("URL nao foi cadastrada");
    }
}
