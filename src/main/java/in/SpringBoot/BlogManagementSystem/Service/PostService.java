package in.SpringBoot.BlogManagementSystem.Service;

import in.SpringBoot.BlogManagementSystem.DTO.CreatePostRequest2;
import in.SpringBoot.BlogManagementSystem.DTO.UpdatePostRequest;
import in.SpringBoot.BlogManagementSystem.DTO.post.PostUpdateRequest;
import in.SpringBoot.BlogManagementSystem.Entity.Post;
import in.SpringBoot.BlogManagementSystem.Entity.User;

import java.util.List;
import java.util.UUID;

public interface PostService {
    List<Post> getAllPosts(UUID categoryId,UUID tagId);

    List<Post> getDraftPosts(User user);

    Post createPost(User user, CreatePostRequest2 createPostRequest2);

    Post updatePost(UUID id, UpdatePostRequest updatePostRequest);
}
