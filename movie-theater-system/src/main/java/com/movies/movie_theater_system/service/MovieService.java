package com.movies.movie_theater_system.service;

import com.movies.movie_theater_system.entity.Movie;

import java.util.List;

public interface MovieService {
    List<Movie> findAll();
    Movie findById(Long id);
    Movie save(Movie movie);
    Movie update(Long id, Movie movie);
    void deleteById(Long id);
    List<Movie> searchByName(String movieName);
    List<Movie> filterByYear(Integer releaseYear);
    List<Movie> findMoviesBetweenYears(Integer start, Integer end);
    Movie findLatestMovieByCity(String city);
}
