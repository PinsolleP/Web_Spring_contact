package fr.fms.contacts.service;

import fr.fms.contacts.exception.CategoryHasContactsException;
import fr.fms.contacts.exception.CategoryNotFoundException;
import fr.fms.contacts.exception.ProtectedCategoryException;
import fr.fms.contacts.model.Category;
import fr.fms.contacts.repository.CategoryRepository;
import fr.fms.contacts.repository.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ContactRepository contactRepository;


    public CategoryService(CategoryRepository categoryRepository, ContactRepository contactRepository) {
        this.categoryRepository = categoryRepository;
        this.contactRepository = contactRepository;
    }

    /**
     * Retrieves all categories.
     *
     * @return a list containing all categories
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    /**
     * Deletes a category if it exists, is not protected
     * and has no associated contacts.
     *
     * @param id the identifier of the category to delete
     * @throws CategoryNotFoundException if the category does not exist
     * @throws ProtectedCategoryException if the category is protected
     * @throws CategoryHasContactsException if the category contains contacts
     */
    public void deleteCategory(Long id) {

        Category category = getCategory(id);

        if (category == null) {
            throw new CategoryNotFoundException(
                    "La catégorie demandée n'existe pas."
            );
        }

        if (category.getName().equalsIgnoreCase("autres")) {
            throw new ProtectedCategoryException(
                    "La catégorie Autres ne peut pas être supprimée."
            );
        }

        if (categoryRepository.existsByIdAndContactsIsNotEmpty(id)) {
            throw new CategoryHasContactsException(
                    "Impossible de supprimer une catégorie contenant des contacts."
            );
        }

        categoryRepository.deleteById(id);
    }


    /**
     * Saves a category in the database.
     *
     * Creates a new category or updates an existing one.
     *
     * @param category the category to save
     * @return the saved category
     */
    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    /**
     * Retrieves a category by its identifier.
     *
     * @param id the category identifier
     * @return the category if found, or null if no category exists with the given identifier
     */
    public Category getCategory(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    /**
     * Returns the total number of categories.
     *
     * @return the number of categories
     */
    public long countCategories() {
        return categoryRepository.count();
    }
}
