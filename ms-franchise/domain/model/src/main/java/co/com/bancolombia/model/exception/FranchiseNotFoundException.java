package co.com.bancolombia.model.exception;

public class FranchiseNotFoundException extends BusinessException{
    public FranchiseNotFoundException(Long id){
        super( "Franchise with id " + id + " not found" );
    }
}
