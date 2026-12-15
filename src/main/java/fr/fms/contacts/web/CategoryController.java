package fr.fms.contacts.web;

import fr.fms.contacts.model.Category;
import fr.fms.contacts.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public String categories(Model model) {

        model.addAttribute("categories", categoryService.getAllCategories());

        return "categories";
    }

    @GetMapping("/category/add")
    public String addCategory(Model model) {

        model.addAttribute("category", new Category());

        return "category";
    }

    @PostMapping("/category/save")
    public String saveCategory(
            @ModelAttribute("category") @Valid Category category,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "category";
        }

        categoryService.saveCategory(category);

        return "redirect:/categories";
    }

    @GetMapping("/category/edit")
    public String editCategory(@RequestParam("id") Long id,
                               Model model) {

        Category category = categoryService.getCategory(id);

        model.addAttribute("category", category);

        return "category";
    }

    @PostMapping("/category/delete")
    public String deleteCategory(@RequestParam("id") Long id,
                                 RedirectAttributes redirectAttributes) {

        categoryService.deleteCategory(id);

        return "redirect:/categories";
    }
}
