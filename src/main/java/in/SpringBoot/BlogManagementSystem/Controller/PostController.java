package in.SpringBoot.BlogManagementSystem.Controller;

import in.SpringBoot.BlogManagementSystem.DTO.CreatePostRequest2;
import in.SpringBoot.BlogManagementSystem.DTO.UpdatePostRequest;
import in.SpringBoot.BlogManagementSystem.DTO.post.PostCreateRequest;
import in.SpringBoot.BlogManagementSystem.DTO.post.PostResponse;
import in.SpringBoot.BlogManagementSystem.DTO.post.PostUpdateRequest;
import in.SpringBoot.BlogManagementSystem.Entity.Post;
import in.SpringBoot.BlogManagementSystem.Entity.User;
import in.SpringBoot.BlogManagementSystem.Service.PostService;
import in.SpringBoot.BlogManagementSystem.Service.UserService;
import in.SpringBoot.BlogManagementSystem.mappers.PostMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostService postService;
    private final PostMapper postMapper;
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<PostResponse>> getAllPosts(
            @RequestParam(required = false) UUID categoryId,
            @RequestParam(required = false) UUID tagId
            ){

        List<Post> posts = postService.getAllPosts(categoryId, tagId);
        List<PostResponse> postDto = posts.stream()
                .map(post -> postMapper.toDto(post))
                .toList();

        return  ResponseEntity.ok(postDto);


    }
    @GetMapping(path = "/drafts")
    public ResponseEntity<List<PostResponse>> getAllDrafts(@RequestParam UUID userId){
        User LoggedInUser = userService.getUserById(userId);
        List<Post> draftPosts = postService.getDraftPosts(LoggedInUser);

        List<PostResponse> postResponses =
                draftPosts.stream()
                .map(post -> postMapper.toDto(post))
                .toList();

        return   ResponseEntity.ok(postResponses);

    }
    @PostMapping
    public ResponseEntity<PostResponse> createPost(
            @RequestParam UUID userId,
            @Valid @RequestBody PostCreateRequest postCreateRequest){

        User loggedInUser = userService.getUserById(userId);
        CreatePostRequest2 createPostRequest2  = postMapper.toCreatePostRequest2(postCreateRequest);

        Post createdPost = postService.createPost(loggedInUser, createPostRequest2);
        PostResponse postResponse = postMapper.toDto(createdPost);

        return new  ResponseEntity<>(postResponse, HttpStatus.CREATED);
    }

    @PutMapping(path = "/{postId}")
    public ResponseEntity<PostResponse> updatePost(
            @PathVariable UUID postId,
            @Valid @RequestBody PostUpdateRequest postUpdateRequest){

        UpdatePostRequest updatePostRequest = postMapper.toUpdatePostRequest(postUpdateRequest);
        Post updatedPost = postService.updatePost(postId, updatePostRequest);
        PostResponse postResponse = postMapper.toDto(updatedPost);
        return ResponseEntity.ok(postResponse);
    }
}

