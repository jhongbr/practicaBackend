package co.com.bancolombia.model.exception;



public class BranchNotFoundException extends BusinessException{

    public BranchNotFoundException(Long id){
        super("Branch with id " + id + " not found");
    }
}
