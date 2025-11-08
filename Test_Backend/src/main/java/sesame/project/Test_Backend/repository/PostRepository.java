package sesame.project.Test_Backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sesame.project.Test_Backend.entity.PostEntity;

@Repository
public interface PostRepository extends JpaRepository<PostEntity,Long> {
}
