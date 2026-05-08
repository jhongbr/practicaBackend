package co.com.bancolombia.model.exception;

public class DatabaseConnectionException extends BusinessException{

    public DatabaseConnectionException() {
        super("Failed to obtain R2DBC Connection");
    }
}
