package in.nixie.numbus.service;

import in.nixie.numbus.dto.MovieDto;
import in.nixie.numbus.dto.RatingDto;
import in.nixie.numbus.entity.MovieEntity;
import in.nixie.numbus.entity.RatingEntity;
import in.nixie.numbus.repository.MovieRepository;
import in.nixie.numbus.repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovieService {

    final MovieRepository movieRepository;

    final RatingRepository ratingRepository;

    public MovieDto saveMovie(MovieDto dto) {

        MovieEntity savedData = movieRepository.save(dto.toEntity());
        if (dto.getRatingDto() == null) {
            throw new RuntimeException("Rating is required");
        }
        dto.setId(savedData.getId());
        RatingEntity ratingEntity = dto.getRatingDto().toEntity();
        ratingEntity.setMovieId(savedData.getId());
        ratingRepository.save(ratingEntity);
        dto.setRatingDto(ratingEntity.toDto());
        return dto;
    }

    public MovieDto getMovieByMovieCode(String movieCode) {

        Optional<MovieEntity> optionalMovieEntity = movieRepository.findByMovieCode(movieCode);


        if (optionalMovieEntity.isEmpty()) {
            throw new RuntimeException("Movie not found");
        }

        MovieEntity movieEntity = optionalMovieEntity.get();

        List<RatingEntity> ratingEntities = ratingRepository.findByMovieId(movieEntity.getId());

        Integer ratingCount = ratingEntities.size();

        MovieDto movieDto = movieEntity.toDto();

        List<RatingDto> ratingDtoList = ratingEntities.stream().map(RatingEntity::toDto).toList();


        movieDto.setRatingDtoList(ratingDtoList);

        movieDto.setRatingCount(ratingCount);
        movieDto.setAverageRating(ratingEntities.stream().mapToDouble(RatingEntity::getScore).average().orElse(0.0));

        return movieDto;
    }
}
