package fr.fms.contacts.exception;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.io.IOException;

@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles exceptions when a category is not found.
     *
     * @param exception the exception thrown
     * @param model the model used to pass data to the view
     * @param response the HTTP response
     * @return the error view
     */
    @ExceptionHandler(CategoryNotFoundException.class)
    public String handleCategoryNotFound(
            CategoryNotFoundException exception,
            Model model,
            HttpServletResponse response) {

        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        model.addAttribute("errorMessage", exception.getMessage());

        return "error";
    }

    /**
     * Handles exceptions when a category contains contacts.
     *
     * @param exception the exception thrown
     * @param model the model used to pass data to the view
     * @param response the HTTP response
     * @return the error view
     */
    @ExceptionHandler(CategoryHasContactsException.class)
    public String handleCategoryHasContacts(
            CategoryHasContactsException exception,
            Model model,
            HttpServletResponse response) {

        response.setStatus(HttpServletResponse.SC_CONFLICT);
        model.addAttribute("errorMessage", exception.getMessage());

        return "error";
    }

    /**
     * Handles exceptions when trying to delete a protected category.
     *
     * @param exception the exception thrown
     * @param model the model used to pass data to the view
     * @param response the HTTP response
     * @return the error view
     */
    @ExceptionHandler(ProtectedCategoryException.class)
    public String handleProtectedCategory(
            ProtectedCategoryException exception,
            Model model,
            HttpServletResponse response) {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        model.addAttribute("errorMessage", exception.getMessage());

        return "error";
    }

    /**
     * Handles requests for contacts that do not exist.
     *
     * @param exception the exception thrown when a contact is not found
     * @param model the model used to pass data to the view
     * @param response the HTTP response
     * @return the error view
     */
    @ExceptionHandler(ContactNotFoundException.class)
    public String handleContactNotFound(
            ContactNotFoundException exception,
            Model model,
            HttpServletResponse response) throws IOException {

        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        model.addAttribute("errorMessage", exception.getMessage());

        return "error";
    }
}
