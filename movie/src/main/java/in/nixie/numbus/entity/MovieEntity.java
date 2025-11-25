package in.nixie.numbus.entity;

import in.nixie.numbus.dto.MovieDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
public class MovieEntity {

    @Id
    private UUID id;

    @Column(name = "movie_code")
    private String movieCode;

    @Column(name = "title")
    private String title;

    @Column(name = "director")
    private String director;

    @Column(name = "release_year")
    private Integer releaseYear;

    public MovieDto toDto() {
        MovieDto dto = new MovieDto();
        dto.setId(id);
        dto.setMovieCode(movieCode);
        dto.setTitle(title);
        dto.setDirector(director);
        dto.setReleaseYear(releaseYear);

        return dto;
    }
}
