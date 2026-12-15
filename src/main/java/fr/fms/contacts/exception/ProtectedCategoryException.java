package fr.fms.contacts.exception;

/**
 * Exception thrown when trying to delete a protected category.
 */
public class ProtectedCategoryException extends RuntimeException {

    public ProtectedCategoryException(String message) {
        super(message);
    }
}
