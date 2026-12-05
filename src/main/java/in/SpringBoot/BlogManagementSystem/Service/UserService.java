package in.SpringBoot.BlogManagementSystem.Service;

import in.SpringBoot.BlogManagementSystem.Entity.User;

import java.util.UUID;

public interface UserService {
    User getUserById(UUID userId);
}
