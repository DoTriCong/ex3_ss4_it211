package com.restaurant.ex3_ss4.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    private String movieId;

    private String title;

    private String genre;

    private double rating;
}
