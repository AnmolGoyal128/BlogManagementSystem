package in.SpringBoot.BlogManagementSystem.DTO.tag;

import lombok.*;

import java.util.UUID;
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TagResponse {
    private UUID id;
    private String name;
    private Integer postCount;
}
