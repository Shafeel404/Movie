package in.nixie.numbus.entity;

import in.nixie.numbus.dto.RatingDto;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Entity
@Getter
@Setter
public class RatingEntity {

    @Id
    private UUID id;

    @Column(name = "movieId")
    private UUID movieId;

    @Column(name = "reviewerName")
    private String reviewerName;

    @Column(name = "score")
    private Integer score;

    @Column(name = "reviewText")
    private String reviewText;

    @Column(name = "ratedOn")
    private Date ratedOn;

    public RatingDto toDto() {
        RatingDto dto = new RatingDto();
        dto.setId(id);
        dto.setMovieId(movieId);
        dto.setReviewerName(reviewerName);
        dto.setScore(score);
        dto.setReviewText(reviewText);
        dto.setRatedOn(ratedOn);
        return dto;
    }
}
