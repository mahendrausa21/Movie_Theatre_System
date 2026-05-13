package com.movies.movie_theater_system.service;

import com.movies.movie_theater_system.entity.Theatre;
import com.movies.movie_theater_system.exception.ResourceNotFoundException;
import com.movies.movie_theater_system.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreServiceImpl implements TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreServiceImpl(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    @Override
    public List<Theatre> findAll() {
        return theatreRepository.findAll();
    }

    @Override
    public Theatre findById(Long id) {
        return theatreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Theatre not found with id " + id));
    }

    @Override
    public Theatre save(Theatre theatre) {
        return theatreRepository.save(theatre);
    }

    @Override
    public Theatre update(Long id, Theatre theatre) {
        Theatre existing = findById(id);
        existing.setTheatreName(theatre.getTheatreName());
        existing.setAddress(theatre.getAddress());
        existing.setCity(theatre.getCity());
        existing.setCapacity(theatre.getCapacity());
        return theatreRepository.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        theatreRepository.deleteById(id);
    }

    @Override
    public List<Theatre> searchByCity(String city) {
        return theatreRepository.findByCityContainingIgnoreCase(city);
    }

    @Override
    public List<Theatre> findLargeTheatres() {
        return theatreRepository.findLargeTheatresWithTheatreInAddress("theatre");
    }

    @Override
    public List<Theatre> findAboveAverageCapacity() {
        return theatreRepository.findTheatresAboveAverageCapacity();
    }
}
