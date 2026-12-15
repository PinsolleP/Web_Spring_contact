package fr.fms.contacts.repository;

import fr.fms.contacts.model.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ContactRepository extends JpaRepository<Contact, Long> {

    /**
     * Searches for contacts whose first name, last name, or email contains
     * the specified search terms, ignoring case differences.
     *
     * @param firstname the first name search term
     * @param lastname the last name search term
     * @param email the email search term
     * @param pageable the pagination configuration
     * @return a page of contacts matching at least one of the search terms
     */
    Page<Contact> findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String firstname,
            String lastname,
            String email,
            Pageable pageable
    );

    /**
     * Finds contacts belonging to the specified category.
     *
     * @param categoryId the category identifier
     * @param pageable the pagination configuration
     * @return a page of contacts belonging to the category
     */
    Page<Contact> findByCategory_Id(Long categoryId, Pageable pageable);

}
