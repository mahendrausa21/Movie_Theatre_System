package com.movies.movie_theater_system.repository;

import com.movies.movie_theater_system.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TheatreRepository extends JpaRepository<Theatre, Long> {

    List<Theatre> findByCityContainingIgnoreCase(String city);

    @Query("SELECT t FROM Theatre t WHERE t.capacity > 200 AND LOWER(t.address) LIKE %:keyword%")
    List<Theatre> findLargeTheatresWithTheatreInAddress(@Param("keyword") String keyword);

    @Query("SELECT t FROM Theatre t WHERE t.capacity > (SELECT AVG(t2.capacity) FROM Theatre t2)")
    List<Theatre> findTheatresAboveAverageCapacity();
}
