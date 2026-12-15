package fr.fms.contacts.exception;

/**
 * Exception thrown when trying to delete a category containing contacts.
 */
public class CategoryHasContactsException extends RuntimeException {

    public CategoryHasContactsException(String message) {
        super(message);
    }
}