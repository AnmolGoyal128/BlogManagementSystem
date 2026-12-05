package in.SpringBoot.BlogManagementSystem.Service.impl;

import in.SpringBoot.BlogManagementSystem.Entity.Tag;
import in.SpringBoot.BlogManagementSystem.Repository.TagRepository;
import in.SpringBoot.BlogManagementSystem.Service.TagService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;

    @Override
    public List<Tag> getTags() {
        return tagRepository.findAllWithPostCount();
    }

    @Transactional
    @Override
    public List<Tag> createTags(Set<String> tagNames) {
        List<Tag> existingTags = tagRepository.findByNameIn(tagNames);
        Set<String> existingTagNames = existingTags.stream()
                .map(tag -> tag.getName())
                .collect(Collectors.toSet());

        List<Tag> newTags = tagNames.stream()
                .filter(name -> !existingTagNames.contains(name))
                .map(name -> Tag.builder()
                        .name(name)
                        .post(new HashSet<>())
                        .build())
                .toList();

        List<Tag> savesTags = new ArrayList<>();

        if (!newTags.isEmpty()) {
            savesTags.addAll(tagRepository.saveAll(newTags));
        }
        savesTags.addAll(existingTags);

        return savesTags;
    }

    @Override
    public void deleteTag(UUID id) {
        tagRepository.findById(id).ifPresent(tag -> {
            if (!tag.getPost().isEmpty()){
                throw new IllegalStateException("Cannot delete tag with posts");

            }
            tagRepository.deleteById(id);

        });
    }

    @Override
    public Tag getTagById(UUID id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tag Not found"));
    }

    @Override
    public List<Tag> getTagsByIds(Set<UUID> tagIds) {
        return tagRepository.findAllById(tagIds);
    }
}
