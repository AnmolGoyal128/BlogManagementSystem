package in.SpringBoot.BlogManagementSystem.Repository;

import in.SpringBoot.BlogManagementSystem.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
/*
 The generic parameters <User, UUID>
 tell Spring Data that this repository manages
 User entities with UUID primary keys.
 */
public interface UserRepository extends JpaRepository<User, UUID> {
}
