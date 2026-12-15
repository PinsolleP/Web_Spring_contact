package fr.fms.contacts.exception;

/**
 * Exception thrown when a category cannot be found.
 */
public class CategoryNotFoundException extends RuntimeException {

    public CategoryNotFoundException(String message) {
        super(message);
    }
}
