package in.SpringBoot.BlogManagementSystem.Service;

import in.SpringBoot.BlogManagementSystem.DTO.category.CategoryCreateRequest;
import in.SpringBoot.BlogManagementSystem.DTO.category.CategoryResponse;
import in.SpringBoot.BlogManagementSystem.Entity.Category;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    /**
     * Lists all categories with their post counts.
     */

    List<Category> listCategories();

    Category createCategory(
            Category category);
    void deleteCategory(UUID id);

    Category getCategoryById(UUID id);
}
