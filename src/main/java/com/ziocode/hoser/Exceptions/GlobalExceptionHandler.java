package com.ziocode.hoser.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {


    // TODO: a lire

    // Cette classe nous permet de gerer les erreurs dans notre service

//    @ExceptionHandler permet de
//    capturer une exception et de définir la réponse HTTP à
//    envoyer, au lieu de laisser Spring renvoyer une erreur brute.

    @ExceptionHandler(PrestationNotFoundException.class)
    public ResponseEntity<String> handlePrestationNotFound(PrestationNotFoundException error) {
        return new ResponseEntity<>(error.getMessage(), HttpStatus.NOT_FOUND);
    }


}
