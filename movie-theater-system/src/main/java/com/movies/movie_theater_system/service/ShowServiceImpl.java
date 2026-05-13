package com.movies.movie_theater_system.service;

import com.movies.movie_theater_system.entity.Show;
import com.movies.movie_theater_system.exception.ResourceNotFoundException;
import com.movies.movie_theater_system.repository.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowServiceImpl implements ShowService {

    private final ShowRepository showRepository;

    public ShowServiceImpl(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    @Override
    public List<Show> findAll() {
        return showRepository.findAll();
    }

    @Override
    public Show findById(Long id) {
        return showRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Show not found with id " + id));
    }

    @Override
    public Show save(Show show) {
        return showRepository.save(show);
    }

    @Override
    public Show update(Long id, Show show) {
        Show existing = findById(id);
        existing.setShowDate(show.getShowDate());
        existing.setShowTime(show.getShowTime());
        existing.setTicketPrice(show.getTicketPrice());
        existing.setMovie(show.getMovie());
        existing.setTheatre(show.getTheatre());
        return showRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        showRepository.deleteById(id);
    }

    @Override
    public List<Show> findShowsByMovieName(String movieName) {
        return showRepository.findShowsByMovieName(movieName);
    }

    @Override
    public List<Object[]> countShowsByMovieName() {
        return showRepository.countShowsByMovieName();
    }
}
