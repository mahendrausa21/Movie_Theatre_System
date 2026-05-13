package com.movies.movie_theater_system.service;

import com.movies.movie_theater_system.entity.Theatre;

import java.util.List;

public interface TheatreService {
    List<Theatre> findAll();
    Theatre findById(Long id);
    Theatre save(Theatre theatre);
    Theatre update(Long id, Theatre theatre);
    void deleteById(Long id);
    List<Theatre> searchByCity(String city);
    List<Theatre> findLargeTheatres();
    List<Theatre> findAboveAverageCapacity();
}
