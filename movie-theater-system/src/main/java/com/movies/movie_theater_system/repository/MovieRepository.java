package com.movies.movie_theater_system.repository;

import com.movies.movie_theater_system.entity.Movie;
import com.movies.movie_theater_system.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByMovieNameContainingIgnoreCase(String movieName);

    List<Movie> findByReleaseYear(Integer releaseYear);

    @Query("SELECT m FROM Movie m WHERE m.releaseYear BETWEEN :start AND :end")
    List<Movie> findMoviesBetweenYears(@Param("start") Integer start, @Param("end") Integer end);

    @Query(value = "SELECT m.* FROM movie m JOIN show_table s ON m.movie_id = s.movie_id JOIN theatre t ON s.theatre_id = t.theatre_id WHERE t.city = :city ORDER BY m.release_year DESC LIMIT 1", nativeQuery = true)
    Movie findLatestMovieByCity(@Param("city") String city);
}
