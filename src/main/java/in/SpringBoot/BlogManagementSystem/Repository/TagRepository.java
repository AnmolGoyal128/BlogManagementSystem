package in.SpringBoot.BlogManagementSystem.Repository;

import in.SpringBoot.BlogManagementSystem.Entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;
import java.util.UUID;
@Repository
public interface TagRepository extends JpaRepository<Tag, UUID> {

    @Query("SELECT t FROM Tag t LEFT JOIN FETCH t.post")
    List<Tag> findAllWithPostCount();

    List<Tag> findByNameIn(Set<String> names);

    List<Tag> id(UUID id);

//    List<Tag> id(UUID id);

    //List<Tag> id(UUID id);
}
