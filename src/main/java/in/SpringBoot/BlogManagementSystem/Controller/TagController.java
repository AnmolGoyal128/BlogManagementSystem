package in.SpringBoot.BlogManagementSystem.Controller;

import in.SpringBoot.BlogManagementSystem.DTO.tag.TagResponse;
import in.SpringBoot.BlogManagementSystem.Entity.Tag;
import in.SpringBoot.BlogManagementSystem.Repository.TagRepository;
import in.SpringBoot.BlogManagementSystem.Service.TagService;
import in.SpringBoot.BlogManagementSystem.mappers.TagMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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
}
