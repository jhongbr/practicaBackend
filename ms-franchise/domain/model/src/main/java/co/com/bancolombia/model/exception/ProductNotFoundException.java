package co.com.bancolombia.model.exception;

public class ProductNotFoundException extends BusinessException{

    public ProductNotFoundException(Long id){
        super("Product with id " + id + " not found");
    }
}
