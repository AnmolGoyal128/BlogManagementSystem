package in.SpringBoot.BlogManagementSystem.DTO;

import in.SpringBoot.BlogManagementSystem.Entity.PostStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdatePostRequest {

    private UUID id;
    private String title;
    private String content;
    private UUID categoryId;
    @Builder.Default
    private Set<UUID> tagId = new HashSet<>();

    private PostStatus status;

    public Set<UUID> getTagIds() {
        return null;
    }
}
