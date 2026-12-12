package in.SpringBoot.BlogManagementSystem.Service.impl;

import in.SpringBoot.BlogManagementSystem.DTO.CreatePostRequest2;
import in.SpringBoot.BlogManagementSystem.DTO.UpdatePostRequest;
import in.SpringBoot.BlogManagementSystem.DTO.post.PostUpdateRequest;
import in.SpringBoot.BlogManagementSystem.Entity.*;
import in.SpringBoot.BlogManagementSystem.Repository.PostRepository;
import in.SpringBoot.BlogManagementSystem.Service.CategoryService;
import in.SpringBoot.BlogManagementSystem.Service.PostService;
import in.SpringBoot.BlogManagementSystem.Service.TagService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private  final PostRepository postRepository;
    private final CategoryService categoryService;
    private final TagService tagService;

    private static final int WORDS_PER_MINUTE = 200;

    @Override
    @Transactional
    public List<Post> getAllPosts(UUID categoryId, UUID tagId) {
        if(categoryId != null && tagId != null) {
           Category category = categoryService.getCategoryById(categoryId);
           Tag tag = tagService.getTagById(tagId);

           return postRepository.findAllByStatusAndCategoryAndTagsContaining(
                   PostStatus.Published,
                   category,
                   tag
           );

        }
        if(categoryId != null) {
            Category category = categoryService.getCategoryById(categoryId);
           return postRepository.findAllByStatusAndCategory(
                    PostStatus.Published,
                    category
            );

        }
        if (tagId != null) {
            Tag tag = tagService.getTagById(tagId);
            return postRepository.findAllByStatusAndTagsContaining(
                    PostStatus.Published,
                    tag
            );
        }
        return postRepository.findAllByStatus(
                PostStatus.Published
        );
    }

    @Override
    public List<Post> getDraftPosts(User user) {
        return postRepository.findAllByAuthorAndStatus(user, PostStatus.Draft);

    }

    @Override
    @Transactional
    public Post createPost(User user, CreatePostRequest2 createPostRequest2) {
        // TODO: Implement post creation logic
        Post newPost = new Post();
        newPost.setTitle(createPostRequest2.getTitle());
        newPost.setContent(createPostRequest2.getContent());
        newPost.setStatus(createPostRequest2.getStatus());
        newPost.setAuthor(user);
        newPost.setReadingTime(calculateReadingTime(createPostRequest2.getContent()));

        Category category = categoryService.getCategoryById(createPostRequest2.getCategoryId());
        newPost.setCategory(category);

        Set<UUID> tagsId = createPostRequest2.getTagIds();

        Set<UUID> tagIds = createPostRequest2.getTagIds();
        List<Tag> tags = tagService.getTagsByIds(tagIds);
        newPost.setTags(new HashSet<>(tags));

        return postRepository.save(newPost);
    }

    @Override
    @Transactional
    public Post updatePost(UUID id, UpdatePostRequest updatePostRequest) {
        // TODO: Implement post update logic
        postRepository.findById(id).ifPresent(post -> {
            post.setTitle(updatePostRequest.getTitle());
            post.setContent(updatePostRequest.getContent());
            post.setStatus(updatePostRequest.getStatus());
            post.setReadingTime(calculateReadingTime(updatePostRequest.getContent()));

            Category category = categoryService.getCategoryById(updatePostRequest.getCategoryId());
            post.setCategory(category);

            Set<UUID> tagIds = updatePostRequest.getTagIds();
            List<Tag> tags = tagService.getTagsByIds(tagIds);
            post.setTags(new HashSet<>(tags));

            postRepository.save(post);
        });

        return postRepository.save(postRepository.findById(id).orElseThrow(() -> new RuntimeException("Post not found")));
    }


    private Integer calculateReadingTime(String content) {
        if (content == null || content.isEmpty()) {
            return 0;
        }

        int wordCount = content.trim().split("\\s+").length;
        return (int) Math.ceil((double) wordCount / WORDS_PER_MINUTE);
    }
}
