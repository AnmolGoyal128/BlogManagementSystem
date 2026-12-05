package in.SpringBoot.BlogManagementSystem.Service.impl;

import in.SpringBoot.BlogManagementSystem.DTO.CreatePostRequest2;
import in.SpringBoot.BlogManagementSystem.Entity.*;
import in.SpringBoot.BlogManagementSystem.Repository.PostRepository;
import in.SpringBoot.BlogManagementSystem.Service.CategoryService;
import in.SpringBoot.BlogManagementSystem.Service.PostService;
import in.SpringBoot.BlogManagementSystem.Service.TagService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

        });
        return postRepository.save(newPost);
    }

    private Integer calculateReadingTime(String content) {
        if (content == null || content.isEmpty()) {
            return null;
        }

        int wordCount = content.trim().split("\\s+").length;
        return (int) Math.ceil((double) wordCount / WORDS_PER_MINUTE);
    }
}
