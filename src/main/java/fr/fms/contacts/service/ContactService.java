package fr.fms.contacts.service;

import fr.fms.contacts.model.Contact;
import fr.fms.contacts.repository.ContactRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class responsible for managing contacts.
 *
 * Provides methods to retrieve, search, paginate and filter contacts.
 */
@Service
public class ContactService {

    private final ContactRepository contactRepository;

    /**
     * Creates a ContactService with the required repository.
     *
     * @param contactRepository the repository used to access contact data
     */
    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    /**
     * Retrieves all contacts.
     *
     * @return a list containing all contacts
     */
    public List<Contact> getAllContacts(){
        return contactRepository.findAll();
    }

    /**
     * Retrieves contacts using pagination.
     *
     * @param page the page number (starting at 0)
     * @param size the number of contacts per page
     * @return a page of contacts
     */
    public Page<Contact> getContactsByPage(int page, int size){
        return contactRepository.findAll(PageRequest.of(page, size, Sort.by("id")));
    }

    /**
     * Searches for contacts by first name, last name or email.
     *
     * @param keyword the search term
     * @param page the page number (starting at 0)
     * @param size the number of contacts per page
     * @return a page of matching contacts
     */
    public Page<Contact> searchContacts(String keyword, int page, int size){
        return contactRepository.findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword, keyword, PageRequest.of(page, size, Sort.by("id")));
    }

    /**
     * Retrieves contacts belonging to a specific category.
     *
     * @param categoryId the category identifier
     * @param page the page number (starting at 0)
     * @param size the number of contacts per page
     * @return a page of contacts belonging to the specified category
     */
    public Page<Contact> getContactsByCategory(Long categoryId, int page, int size) {
        return contactRepository.findByCategory_Id(
                categoryId,
                PageRequest.of(page, size, Sort.by("id"))
        );
    }

    /**
     * Retrieves a contact by its identifier.
     *
     * @param id the contact identifier
     * @return the contact if found, or null if no contact exists with the given identifier
     */
    public Contact getContact(Long id) {

        return contactRepository.findById(id).orElse(null);
    }

    /**
     * Deletes a contact by its identifier.
     *
     * @param id the identifier of the contact to delete
     */
    public void deleteContact(Long id) {
        contactRepository.deleteById(id);
    }

    /**
     * Saves a contact in the database.
     *
     * Creates a new contact or updates an existing one.
     *
     * @param contact the contact to save
     * @return the saved contact
     */
    public Contact saveContact(Contact contact) {
        return contactRepository.save(contact);
    }

    /**
     * Returns the total number of contacts.
     *
     * @return the number of contacts
     */
    public long countContacts() {
        return contactRepository.count();
    }
}
