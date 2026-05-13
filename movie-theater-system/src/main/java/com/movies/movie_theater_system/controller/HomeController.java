package com.movies.movie_theater_system.controller;

import com.movies.movie_theater_system.entity.Movie;
import com.movies.movie_theater_system.entity.Show;
import com.movies.movie_theater_system.entity.Theatre;
import com.movies.movie_theater_system.service.MovieService;
import com.movies.movie_theater_system.service.ShowService;
import com.movies.movie_theater_system.service.TheatreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    private final MovieService movieService;
    private final TheatreService theatreService;
    private final ShowService showService;

    public HomeController(MovieService movieService, TheatreService theatreService, ShowService showService) {
        this.movieService = movieService;
        this.theatreService = theatreService;
        this.showService = showService;
    }

    @GetMapping({"/", "/index"})
    public String home(Model model, @RequestParam(required = false) String search, @RequestParam(required = false) Integer year) {
        List<Movie> movies = (search != null && !search.isBlank()) ? movieService.searchByName(search) : movieService.findAll();
        if (year != null) {
            movies = movieService.filterByYear(year);
            model.addAttribute("filterYear", year);
        }

        List<Show> runningShows = showService.findAll();
        List<Theatre> theatres = theatreService.findAll();
        Movie latestMovie = movieService.findLatestMovieByCity("Mumbai");

        model.addAttribute("movies", movies);
        model.addAttribute("runningShows", runningShows);
        model.addAttribute("theatres", theatres);
        model.addAttribute("latestMovie", latestMovie);
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Movie> movies = movieService.findAll();
        List<Theatre> theatres = theatreService.findAll();
        List<Show> shows = showService.findAll();
        model.addAttribute("movieCount", movies.size());
        model.addAttribute("theatreCount", theatres.size());
        model.addAttribute("showCount", shows.size());
        model.addAttribute("latestMovies", movieService.findMoviesBetweenYears(2020, 2026));
        model.addAttribute("topTheatres", theatreService.findAboveAverageCapacity());
        model.addAttribute("showFrequency", showService.countShowsByMovieName());
        return "dashboard";
    }
}
