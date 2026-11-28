package in.SpringBoot.BlogManagementSystem.Controller;

import in.SpringBoot.BlogManagementSystem.DTO.category.CategoryCreateRequest;
import in.SpringBoot.BlogManagementSystem.DTO.category.CategoryResponse;
import in.SpringBoot.BlogManagementSystem.Entity.Category;
import in.SpringBoot.BlogManagementSystem.Repository.CategoryRepository;
import in.SpringBoot.BlogManagementSystem.Service.CategoryService;
import in.SpringBoot.BlogManagementSystem.mappers.CategoryMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> ListCategory(){
        // TODO
        List<CategoryResponse> categories =
                categoryService.listCategories()
                        .stream()
                        .map(category -> categoryMapper.categoryToCategoryResponse(category))
                        .toList();

        return ResponseEntity.ok(categories);

    }
    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(
            @Valid @RequestBody CategoryCreateRequest categoryCreateRequest){
        // TODO
        Category categoryToCreate = categoryMapper.toEntity(categoryCreateRequest);

        Category savedCategory = categoryService.createCategory(categoryToCreate);

        return new ResponseEntity<>(
                categoryMapper.categoryToCategoryResponse(savedCategory),
                HttpStatus.CREATED
        );

    }
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID id){

        categoryService.deleteCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

}
