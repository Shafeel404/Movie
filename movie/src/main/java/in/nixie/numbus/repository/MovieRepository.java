package in.nixie.numbus.repository;

import in.nixie.numbus.entity.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface MovieRepository extends JpaRepository<MovieEntity, UUID> {

    Optional<MovieEntity> findByMovieCode(String movieCode);
}
