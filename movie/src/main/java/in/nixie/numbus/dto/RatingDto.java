package in.nixie.numbus.dto;

import in.nixie.numbus.entity.RatingEntity;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Getter
@Setter
public class RatingDto {

    private UUID id;
    private UUID movieId;
    private String reviewerName;
    private Integer score;
    private String reviewText;
    private Date ratedOn;

    public RatingEntity toEntity() {
        RatingEntity entity = new RatingEntity();
        entity.setId(UUID.randomUUID());
        entity.setMovieId(movieId);
        entity.setReviewerName(reviewerName);
        entity.setScore(score);
        entity.setReviewText(reviewText);
        entity.setRatedOn(ratedOn);
        return entity;
    }
}
