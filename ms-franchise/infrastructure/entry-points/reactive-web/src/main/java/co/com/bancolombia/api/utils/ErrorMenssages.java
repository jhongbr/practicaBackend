package co.com.bancolombia.api.utils;

public class ErrorMenssages {

    private ErrorMenssages() {}

    //mensaje para franquicia
    public static final String NAME_REQUIRED = "The field 'name' is required";
    //mensaje para sucursal
    public static final String FRANCHISE_ID_REQUIRED = "The field 'franchiseId' is required";
    //mensaje para producto
    public static final String BRANCH_ID_REQUIRED = "The field 'branchId' is required";
    public static final String PRODUCT_STOCK_INVALID = "The field 'stock' must be greater than 0";
    //Mensaje de validacion para el id
    public static final String ID_INVALID = "The field 'id' must be a valid number";

}
