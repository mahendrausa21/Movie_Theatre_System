package com.movies.movie_theater_system.controller;

import com.movies.movie_theater_system.entity.Movie;
import com.movies.movie_theater_system.entity.Show;
import com.movies.movie_theater_system.entity.Theatre;
import com.movies.movie_theater_system.service.MovieService;
import com.movies.movie_theater_system.service.ShowService;
import com.movies.movie_theater_system.service.TheatreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/shows")
public class ShowController {

    private final ShowService showService;
    private final MovieService movieService;
    private final TheatreService theatreService;

    public ShowController(ShowService showService, MovieService movieService, TheatreService theatreService) {
        this.showService = showService;
        this.movieService = movieService;
        this.theatreService = theatreService;
    }

    @GetMapping
    public String listShows(Model model, @RequestParam(required = false) String movieName) {
        List<Show> shows = showService.findAll();
        if (movieName != null && !movieName.isBlank()) {
            shows = showService.findShowsByMovieName(movieName);
            model.addAttribute("movieName", movieName);
        }
        model.addAttribute("shows", shows);
        model.addAttribute("movies", movieService.findAll());
        model.addAttribute("theatres", theatreService.findAll());
        return "shows";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("show", new Show());
        model.addAttribute("movies", movieService.findAll());
        model.addAttribute("theatres", theatreService.findAll());
        return "add-show";
    }

    @PostMapping("/save")
    public String saveShow(@Valid @ModelAttribute("show") Show show, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("movies", movieService.findAll());
            model.addAttribute("theatres", theatreService.findAll());
            return "add-show";
        }
        if (show.getMovie() != null && show.getMovie().getMovieId() != null) {
            show.setMovie(movieService.findById(show.getMovie().getMovieId()));
        }
        if (show.getTheatre() != null && show.getTheatre().getTheatreId() != null) {
            show.setTheatre(theatreService.findById(show.getTheatre().getTheatreId()));
        }
        showService.save(show);
        return "redirect:/shows";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("show", showService.findById(id));
        model.addAttribute("movies", movieService.findAll());
        model.addAttribute("theatres", theatreService.findAll());
        return "add-show";
    }

    @GetMapping("/delete/{id}")
    public String deleteShow(@PathVariable Long id) {
        showService.deleteById(id);
        return "redirect:/shows";
    }
}
