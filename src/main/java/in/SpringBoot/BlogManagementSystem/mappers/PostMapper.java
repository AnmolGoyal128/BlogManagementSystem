package in.SpringBoot.BlogManagementSystem.mappers;

import in.SpringBoot.BlogManagementSystem.DTO.CreatePostRequest2;
import in.SpringBoot.BlogManagementSystem.DTO.UpdatePostRequest;
import in.SpringBoot.BlogManagementSystem.DTO.post.PostCreateRequest;
import in.SpringBoot.BlogManagementSystem.DTO.post.PostResponse;
import in.SpringBoot.BlogManagementSystem.DTO.post.PostUpdateRequest;
import in.SpringBoot.BlogManagementSystem.Entity.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PostMapper {

    @Mapping(target = "author", source = "author")
    @Mapping(target = "category", source = "category")
    @Mapping(target = "tags", source = "tags")
    PostResponse toDto(Post post);

//    @Mapping(target = "author", source = "author", ignore = true)
//    @Mapping(target = "category", source = "category", ignore = true)
//    @Mapping(target = "tags", source = "tags", ignore = true)
    CreatePostRequest2 toCreatePostRequest2(PostCreateRequest postCreateRequest);

    UpdatePostRequest toUpdatePostRequest(PostUpdateRequest postUpdateRequest);


}
