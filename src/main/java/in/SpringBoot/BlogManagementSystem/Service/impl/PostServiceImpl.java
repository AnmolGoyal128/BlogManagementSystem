package in.SpringBoot.BlogManagementSystem.Service.impl;

import in.SpringBoot.BlogManagementSystem.Entity.Post;
import in.SpringBoot.BlogManagementSystem.Repository.PostRepository;
import in.SpringBoot.BlogManagementSystem.Service.CategoryService;
import in.SpringBoot.BlogManagementSystem.Service.PostService;
import in.SpringBoot.BlogManagementSystem.Service.TagService;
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
    public List<Post> getAllPosts(UUID categoryId, UUID tagId) {
        if(categoryId != null && tagId != null) {

        }
    }
}
