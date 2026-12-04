package in.SpringBoot.BlogManagementSystem.Service;

import in.SpringBoot.BlogManagementSystem.Entity.Post;

import java.util.List;
import java.util.UUID;

public interface PostService {
    List<Post> getAllPosts(UUID categoryId,UUID tagId);
}
