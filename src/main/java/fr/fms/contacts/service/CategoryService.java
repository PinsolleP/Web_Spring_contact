package fr.fms.contacts.service;

import fr.fms.contacts.repository.CategoryRepository;
import fr.fms.contacts.repository.ContactRepository;

public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
}
