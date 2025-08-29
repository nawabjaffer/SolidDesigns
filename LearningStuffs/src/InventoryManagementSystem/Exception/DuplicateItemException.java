package InventoryManagementSystem.Exception;

public class DuplicateItemException extends RuntimeException {

    private String message;
    private String error;
    DuplicateItemException(String message, String error) {
        super(message);
    }


}
