package in.SpringBoot.BlogManagementSystem.Service.impl;

import in.SpringBoot.BlogManagementSystem.Entity.Category;
import in.SpringBoot.BlogManagementSystem.Entity.Post;
import in.SpringBoot.BlogManagementSystem.Entity.PostStatus;
import in.SpringBoot.BlogManagementSystem.Entity.Tag;
import in.SpringBoot.BlogManagementSystem.Repository.PostRepository;
import in.SpringBoot.BlogManagementSystem.Service.CategoryService;
import in.SpringBoot.BlogManagementSystem.Service.PostService;
import in.SpringBoot.BlogManagementSystem.Service.TagService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private  final PostRepository postRepository;
    private final CategoryService categoryService;
    private final TagService tagService;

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
}
