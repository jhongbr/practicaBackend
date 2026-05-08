package co.com.bancolombia.model.exception;

public class BusinessException extends RuntimeException {

    //Manejado de excepciones claras para el negocio, con mensajes claros y específicos para cada caso de error.
    public BusinessException(String message){
        super(message);
    };
}
