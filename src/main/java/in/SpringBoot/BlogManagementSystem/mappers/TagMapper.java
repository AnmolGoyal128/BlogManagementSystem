package in.SpringBoot.BlogManagementSystem.mappers;

import in.SpringBoot.BlogManagementSystem.DTO.tag.TagResponse;
import in.SpringBoot.BlogManagementSystem.Entity.Post;
import in.SpringBoot.BlogManagementSystem.Entity.PostStatus;
import in.SpringBoot.BlogManagementSystem.Entity.Tag;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TagMapper {

    @Mapping(target = "postCount", source = "post",
            qualifiedByName = "calculatePostCount")
    TagResponse toTagResponse(Tag tag);

    @Named("calculatePostCount")
    default Integer calculatePostCount(Set<Post> posts) {
        if (posts == null) {
            return 0;
        }
        return (int)posts.stream()
                .filter(post -> PostStatus.Published.equals(post.getStatus()))
                .count();
    }
}
