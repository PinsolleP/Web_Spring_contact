package fr.fms.contacts.service;

import fr.fms.contacts.model.Contact;
import fr.fms.contacts.repository.ContactRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public List<Contact> getAllContacts(){
        return contactRepository.findAll();
    }

    public Page<Contact> getContactsByPage(int page, int size){
        return contactRepository.findAll(PageRequest.of(page, size, Sort.by("id")));
    }

    public Page<Contact> searchContacts(String keyword, int page, int size){
        return contactRepository.findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCaseOrEmailContainingIgnoreCase(keyword, keyword, keyword, PageRequest.of(page, size));
    }

    public Page<Contact> getContactsByCategory(Long categoryId, int page, int size) {
        return contactRepository.findByCategory_Id(
                categoryId,
                PageRequest.of(page, size, Sort.by("id"))
        );
    }

    public Contact getContact(Long id) {
        return contactRepository.findById(id).orElse(null);
    }
}
