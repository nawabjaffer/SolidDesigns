package InventoryManagementSystem.Exception;

public class IllegalQuantityException extends RuntimeException {
    private String message;
    private String error;

    IllegalQuantityException(String message, String error) {
        super(message);
    }


}
