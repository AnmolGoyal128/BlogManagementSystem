package in.SpringBoot.BlogManagementSystem.mappers;

import in.SpringBoot.BlogManagementSystem.DTO.category.CategoryCreateRequest;
import in.SpringBoot.BlogManagementSystem.DTO.category.CategoryResponse;
import in.SpringBoot.BlogManagementSystem.Entity.Category;
import in.SpringBoot.BlogManagementSystem.Entity.Post;
import in.SpringBoot.BlogManagementSystem.Entity.PostStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    @Mapping(target = "postCount", source = "posts", qualifiedByName = "calculatePostCount")
    CategoryResponse categoryToCategoryResponse(Category category);

    Category toEntity(CategoryCreateRequest categoryCreateRequest);

    @Named("calculatePostCount")
    default long calculatePostCount(List<Post> posts) {
        if(null == posts){
            return 0;
        }
        return posts.stream()
                .filter(post -> PostStatus.Published.equals(post.getStatus()))
                .count();
    }

}
