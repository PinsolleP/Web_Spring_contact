package fr.fms.contacts.web;

import fr.fms.contacts.exception.ContactNotFoundException;
import fr.fms.contacts.model.Contact;
import fr.fms.contacts.service.CategoryService;
import fr.fms.contacts.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.util.UUID;

/**
 * Handles HTTP requests related to contacts.
 *
 * Provides operations to display, create, update and delete contacts.
 */
@Controller
public class ContactController {

    private final Path uploadDir = Paths.get("uploads");
    private final ContactService contactService;
    private final CategoryService categoryService;

    /**
     * Constructs the contact controller.
     *
     * @param contactService the contact service
     * @param categoryService the category service
     */
    public ContactController(ContactService contactService, CategoryService categoryService) {
        this.contactService = contactService;
        this.categoryService = categoryService;
    }

    /**
     * Displays the contact list with pagination and search functionality.
     *
     * @param model the model used to pass data to the view
     * @param page the current page number
     * @param keyword the search keyword
     * @return the name of the contacts view
     */
    @GetMapping("/home")
    public String home(Model model,
                       @RequestParam(name="page", defaultValue = "0")int page,
                       @RequestParam(name="keyword", defaultValue = "")String keyword,
                       @RequestParam(name="categoryId", required = false) Long categoryId){

        Page<Contact> contacts;

        if (categoryId != null) {
            contacts = contactService.getContactsByCategory(categoryId, page, 5);
        } else {
            contacts = contactService.searchContacts(keyword, page, 5);
        }

        model.addAttribute("listContact", contacts);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("totalContacts", contactService.countContacts());
        model.addAttribute("totalCategories", categoryService.countCategories());

        return "contacts";
    }

    /**
     * Deletes a contact and redirects to the contact list.
     *
     * Preserves the current page number and search keyword after deletion.
     *
     * @param id the identifier of the contact to delete
     * @param page the current page number
     * @param keyword the search keyword
     * @param redirectAttributes attributes passed to the redirected request
     * @return a redirect to the contact list
     */
    @PostMapping("/delete")
    public String deleteContact(@RequestParam("id") Long id,
                            @RequestParam(name="page", defaultValue = "0")int page,
                            @RequestParam(name="keyword",defaultValue = "")String keyword,
                            RedirectAttributes redirectAttributes){

        contactService.deleteContact(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);

        return "redirect:/home";
    }

    /**
     * Displays the form for creating a new contact.
     *
     * Initializes an empty contact and retrieves all available categories.
     *
     * @param model the model used to pass data to the view
     * @return the name of the contact form view
     */
    @GetMapping("/contact")
    public String contact(Model model){

        model.addAttribute("contact", new Contact());
        model.addAttribute("categories", categoryService.getAllCategories());

        return "contact";
    }

    /**
     * Validates and saves a contact.
     *
     * If validation fails, redisplays the contact form with validation errors
     * and reloads the available categories.
     *
     * @param contact the contact to save
     * @param bindingResult the result of the validation process
     * @param model the model used to pass data to the view
     * @return the contact form view if validation fails, or a redirect to the contact list
     */
    @PostMapping("/save")
    public String saveContact(@ModelAttribute("contact") @Valid Contact contact,
                              BindingResult bindingResult,
                              Model model,
                              @RequestParam(value = "photo", required = false) MultipartFile photo){

        if(bindingResult.hasErrors()){
            model.addAttribute("categories", categoryService.getAllCategories());
            return "contact";
        }

        if (photo != null && !photo.isEmpty()) {
            try {
                Files.createDirectories(uploadDir);

                String extension = photo.getOriginalFilename()
                        .substring(photo.getOriginalFilename().lastIndexOf("."));

                String photoName = UUID.randomUUID() + extension;

                Path filePath = uploadDir.resolve(photoName);

                Files.copy(photo.getInputStream(), filePath);

                contact.setPhotoName(photoName);

            } catch (IOException e) {
                throw new RuntimeException("Unable to save contact photo", e);
            }
        }

        contactService.saveContact(contact);
        return "redirect:/home";
    }

    /**
     * Displays the form for editing an existing contact.
     *
     * Retrieves the contact by its identifier and loads all available categories.
     *
     * @param model the model used to pass data to the view
     * @param id the identifier of the contact to edit
     * @return the name of the contact form view
     */
    @GetMapping("/edit")
    public String editContact(Model model, @RequestParam("id") Long id) {

        Contact contact = contactService.getContact(id);
        model.addAttribute("contact", contact);
        model.addAttribute("categories", categoryService.getAllCategories());

        return "contact";
    }

    /**
     * Displays the details of a contact.
     *
     * @param id the identifier of the contact
     * @param model the model used to pass data to the view
     * @return the contact detail view
     */
    @GetMapping("/detail")
    public String detailContact(Model model, @RequestParam("id") Long id) {

        Contact contact = contactService.getContact(id);

        if (contact == null) {
            throw new ContactNotFoundException("Contact not found with id: " + id);
        }

        model.addAttribute("contact", contact);

        return "contact-detail";
    }
}

