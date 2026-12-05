package in.SpringBoot.BlogManagementSystem.Repository;

import in.SpringBoot.BlogManagementSystem.Entity.Category;
import in.SpringBoot.BlogManagementSystem.Entity.Post;
import in.SpringBoot.BlogManagementSystem.Entity.PostStatus;
import in.SpringBoot.BlogManagementSystem.Entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;
import java.util.UUID;
@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {

    List<Post> findAllByStatusAndCategoryAndTagsContaining(PostStatus status, Category category, Tag tag);

    List<Post> findAllByStatusAndCategory(PostStatus status, Category category);

    List<Post> findAllByStatusAndTagsContaining(PostStatus status, Tag tag);

    List<Post> findAllByStatus(PostStatus status);
}
