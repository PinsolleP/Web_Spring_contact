package fr.fms.contacts.web;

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
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ContactController {

    private final ContactService contactService;
    private final CategoryService categoryService;

    public ContactController(ContactService contactService, CategoryService categoryService) {
        this.contactService = contactService;
        this.categoryService = categoryService;
    }

    @GetMapping("/home")
    public String home(Model model, @RequestParam(name ="page", defaultValue = "0")int page,
                       @RequestParam(name="keyword", defaultValue = "")String keyword){

        Page<Contact> contacts = contactService.searchContacts(keyword, page, 5);

        model.addAttribute("listContact", contacts);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categories", categoryService.getAllCategories());

        return "contacts";
    }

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

    @GetMapping("/contact")
    public String contact(Model model){

        model.addAttribute("contact", new Contact());
        model.addAttribute("categories", categoryService.getAllCategories());

        return "contact";
    }

    @PostMapping("/save")
    public String saveContact(@ModelAttribute("contact") @Valid Contact contact, BindingResult bindingResult, Model model){

        if(bindingResult.hasErrors()){
            model.addAttribute("categories", categoryService.getAllCategories());
            return "contact";
        }

        contactService.saveContact(contact);
        return "redirect:/home";
    }

    @GetMapping("/edit")
    public String editContact(Model model, @RequestParam("id") Long id) {

        Contact contact = contactService.getContact(id);
        model.addAttribute("contact", contact);
        model.addAttribute("categories", categoryService.getAllCategories());

        return "contact";
    }
}

