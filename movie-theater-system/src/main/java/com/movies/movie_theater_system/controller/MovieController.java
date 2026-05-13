package com.movies.movie_theater_system.controller;

import com.movies.movie_theater_system.entity.Movie;
import com.movies.movie_theater_system.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public String listMovies(Model model, @RequestParam(required = false) String search, @RequestParam(required = false) Integer year) {
        List<Movie> movies = movieService.findAll();
        if (search != null && !search.isBlank()) {
            movies = movieService.searchByName(search);
            model.addAttribute("search", search);
        }
        if (year != null) {
            movies = movieService.filterByYear(year);
            model.addAttribute("year", year);
        }
        model.addAttribute("movies", movies);
        return "movies";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "add-movie";
    }

    @PostMapping("/save")
    public String saveMovie(@Valid @ModelAttribute("movie") Movie movie, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add-movie";
        }
        movieService.save(movie);
        return "redirect:/movies";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("movie", movieService.findById(id));
        return "add-movie";
    }

    @GetMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieService.deleteById(id);
        return "redirect:/movies";
    }
}
