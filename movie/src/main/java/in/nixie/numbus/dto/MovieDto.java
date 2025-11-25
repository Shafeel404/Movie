package in.nixie.numbus.dto;

import in.nixie.numbus.entity.MovieEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;


@Getter
@Setter
public class MovieDto {
    private UUID id;
    private String movieCode;
    private String title;
    private String director;
    private Integer releaseYear;
    private RatingDto ratingDto;
    private List<RatingDto> ratingDtoList;
    private Integer ratingCount;
    private Double averageRating;
    private String scoreDistribution;

    public MovieEntity toEntity() {
        MovieEntity entity = new MovieEntity();
        entity.setId(UUID.randomUUID());
        entity.setMovieCode(movieCode);
        entity.setTitle(title);
        entity.setDirector(director);
        entity.setReleaseYear(releaseYear);

        return entity;

    }
}