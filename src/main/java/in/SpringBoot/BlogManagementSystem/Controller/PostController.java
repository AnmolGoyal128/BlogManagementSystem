package in.SpringBoot.BlogManagementSystem.Controller;

import in.SpringBoot.BlogManagementSystem.DTO.post.PostResponse;
import in.SpringBoot.BlogManagementSystem.Entity.Post;
import in.SpringBoot.BlogManagementSystem.Entity.User;
import in.SpringBoot.BlogManagementSystem.Service.PostService;
import in.SpringBoot.BlogManagementSystem.Service.UserService;
import in.SpringBoot.BlogManagementSystem.mappers.PostMapper;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
}
