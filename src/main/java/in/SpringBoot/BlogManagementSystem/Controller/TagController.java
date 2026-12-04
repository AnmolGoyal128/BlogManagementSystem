package in.SpringBoot.BlogManagementSystem.Controller;

import in.SpringBoot.BlogManagementSystem.DTO.tag.TagCreateRequest;
import in.SpringBoot.BlogManagementSystem.DTO.tag.TagResponse;
import in.SpringBoot.BlogManagementSystem.Entity.Tag;
import in.SpringBoot.BlogManagementSystem.Repository.TagRepository;
import in.SpringBoot.BlogManagementSystem.Service.TagService;
import in.SpringBoot.BlogManagementSystem.mappers.TagMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;
    private  final TagMapper tagMapper;

    @GetMapping
    public ResponseEntity<List<TagResponse>> getAllTags(){
        List<Tag> tags = tagService.getTags();

        List<TagResponse> tagResponses = tags.stream()
                .map(tag -> tagMapper.toTagResponse(tag))
                .toList();

        return  ResponseEntity.ok(tagResponses);

    }
    @PostMapping
    public ResponseEntity<List<TagResponse>> createTags(@RequestBody TagCreateRequest tagCreateRequest){

        List<Tag> savedTag =
                tagService.createTags(tagCreateRequest.getName());

        List<TagResponse> createTagResponse =
                savedTag
                        .stream()
                        .map(tag -> tagMapper.toTagResponse(tag))
                        .toList();

        return new ResponseEntity<>(
                createTagResponse,
                HttpStatus.CREATED
        );
    }
    @DeleteMapping(path = "/{id}")
    public  ResponseEntity<Void> deleteTags(@PathVariable UUID id){

        tagService.deleteTag(id);
        return  ResponseEntity.noContent().build();
    }

}
