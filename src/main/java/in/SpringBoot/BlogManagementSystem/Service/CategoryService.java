package in.SpringBoot.BlogManagementSystem.Service;

import in.SpringBoot.BlogManagementSystem.DTO.category.CategoryCreateRequest;
import in.SpringBoot.BlogManagementSystem.DTO.category.CategoryResponse;
import in.SpringBoot.BlogManagementSystem.Entity.Category;

import java.util.List;

public interface CategoryService {
    /**
     * Lists all categories with their post counts.
     */

    List<CategoryResponse> listCategories();

    CategoryCreateRequest createCategory(
            CategoryCreateRequest categoryCreateRequest);
}
