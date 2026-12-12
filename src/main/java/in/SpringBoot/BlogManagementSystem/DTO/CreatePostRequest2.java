package in.SpringBoot.BlogManagementSystem.DTO;

import in.SpringBoot.BlogManagementSystem.Entity.PostStatus;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import lombok.*;
import org.springframework.web.bind.annotation.GetMapping;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreatePostRequest2 {

    private String title;
    private String content;
    private UUID categoryId;
    private Set<UUID> tagIds = new HashSet<>();
    private PostStatus status;
}
