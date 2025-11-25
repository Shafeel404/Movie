package in.nixie.numbus.repository;

import in.nixie.numbus.entity.RatingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RatingRepository extends JpaRepository<RatingEntity, UUID> {

    List<RatingEntity> findByMovieId(UUID id);
}
