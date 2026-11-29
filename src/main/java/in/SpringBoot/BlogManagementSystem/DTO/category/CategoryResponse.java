package in.SpringBoot.BlogManagementSystem.DTO.category;

import lombok.*;

import java.util.UUID;
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoryResponse {
    private UUID id;
    private String name;
    private Long postCount;

    /*
    Notice something important:

The response DTO contains postCount, but the entity doesn't.
Why?
Because the entity stores the actual relationship (List<Post>), while the response DTO provides a simplified representation (postCount).

This is one of the biggest reasons we use DTOs.
     */
}
