package com.ziocode.hoser.Exceptions;



/**
 * Exception métier indiquant qu'une prestation n'a pas été trouvée.
 * Cette exception est levée dans la couche service et gérée globalement
 * par un ControllerAdvice.
 */

public class PrestationNotFoundException extends RuntimeException{

    public PrestationNotFoundException(String  message) {
        super(message);
    }
}
