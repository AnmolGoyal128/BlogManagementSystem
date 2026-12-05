package in.SpringBoot.BlogManagementSystem.mappers;

import in.SpringBoot.BlogManagementSystem.DTO.post.PostResponse;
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

}
