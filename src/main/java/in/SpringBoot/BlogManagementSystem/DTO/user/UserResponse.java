package in.SpringBoot.BlogManagementSystem.DTO.user;

import jakarta.validation.constraints.Email;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    private UUID id;
    @Email
    private String email;
    private String name;
    private LocalDateTime createdAt;
}
