package in.nixie.numbus.controller;

import in.nixie.numbus.dto.MovieDto;
import in.nixie.numbus.repository.RatingRepository;
import in.nixie.numbus.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MovieController {

    final MovieService movieService;

    @PostMapping("/movies")
    public MovieDto saveMovie(@RequestBody MovieDto dto) {
        return movieService.saveMovie(dto);
    }

    @GetMapping("/movies/{movieCode}")
    public MovieDto getMovieByMovieCode(@PathVariable String movieCode) {
        System.out.println(movieCode);
        return movieService.getMovieByMovieCode(movieCode);
    }
}
