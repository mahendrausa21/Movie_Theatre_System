package com.movies.movie_theater_system.service;

import com.movies.movie_theater_system.entity.Movie;
import com.movies.movie_theater_system.exception.ResourceNotFoundException;
import com.movies.movie_theater_system.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public List<Movie> findAll() {
        return movieRepository.findAll();
    }

    @Override
    public Movie findById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found with id " + id));
    }

    @Override
    public Movie save(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public Movie update(Long id, Movie movie) {
        Movie existing = findById(id);
        existing.setMovieName(movie.getMovieName());
        existing.setGenre(movie.getGenre());
        existing.setLanguage(movie.getLanguage());
        existing.setReleaseYear(movie.getReleaseYear());
        existing.setDuration(movie.getDuration());
        existing.setRating(movie.getRating());
        existing.setPosterUrl(movie.getPosterUrl());
        return movieRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        movieRepository.deleteById(id);
    }

    @Override
    public List<Movie> searchByName(String movieName) {
        return movieRepository.findByMovieNameContainingIgnoreCase(movieName);
    }

    @Override
    public List<Movie> filterByYear(Integer releaseYear) {
        return movieRepository.findByReleaseYear(releaseYear);
    }

    @Override
    public List<Movie> findMoviesBetweenYears(Integer start, Integer end) {
        return movieRepository.findMoviesBetweenYears(start, end);
    }

    @Override
    public Movie findLatestMovieByCity(String city) {
        return movieRepository.findLatestMovieByCity(city);
    }
}
