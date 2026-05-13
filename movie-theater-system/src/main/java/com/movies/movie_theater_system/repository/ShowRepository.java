package com.movies.movie_theater_system.repository;

import com.movies.movie_theater_system.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {

    @Query("SELECT s FROM Show s WHERE LOWER(s.movie.movieName) LIKE %:movieName%")
    List<Show> findShowsByMovieName(@Param("movieName") String movieName);

    @Query(value = "SELECT m.movie_name AS movieName, COUNT(s.show_id) AS showCount FROM movie m JOIN show_table s ON m.movie_id = s.movie_id GROUP BY m.movie_name", nativeQuery = true)
    List<Object[]> countShowsByMovieName();
}
