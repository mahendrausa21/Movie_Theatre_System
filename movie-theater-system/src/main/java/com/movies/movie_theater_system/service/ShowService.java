package com.movies.movie_theater_system.service;

import com.movies.movie_theater_system.entity.Show;

import java.util.List;

public interface ShowService {
    List<Show> findAll();
    Show findById(Long id);
    Show save(Show show);
    Show update(Long id, Show show);
    void deleteById(Long id);
    List<Show> findShowsByMovieName(String movieName);
    List<Object[]> countShowsByMovieName();
}
