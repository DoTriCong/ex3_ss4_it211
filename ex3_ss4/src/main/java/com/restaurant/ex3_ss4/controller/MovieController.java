package com.restaurant.ex3_ss4.controller;

import com.restaurant.ex3_ss4.model.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private final List<Movie> movies = new ArrayList<>();

    public MovieController() {

        movies.add(
                new Movie(
                        "M001",
                        "Inception",
                        "Sci-Fi",
                        8.8
                )
        );

        movies.add(
                new Movie(
                        "M002",
                        "Parasite",
                        "Drama",
                        8.6
                )
        );

        movies.add(
                new Movie(
                        "M003",
                        "Interstellar",
                        "Sci-Fi",
                        8.9
                )
        );
    }

    // GET MOVIE BY ID
    @GetMapping("/{movieId}")
    public Movie getMovieById(
            @PathVariable String movieId
    ) {

        return movies.stream()
                .filter(
                        movie ->
                                movie.getMovieId()
                                        .equals(movieId)
                )
                .findFirst()
                .orElse(null);
    }

    // FILTER MOVIES BY GENRE
    @GetMapping
    public List<Movie> getMoviesByGenre(
            @RequestParam String genre
    ) {

        return movies.stream()
                .filter(
                        movie ->
                                movie.getGenre()
                                        .equalsIgnoreCase(genre)
                )
                .collect(Collectors.toList());
    }
}