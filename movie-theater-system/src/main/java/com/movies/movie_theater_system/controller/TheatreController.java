package com.movies.movie_theater_system.controller;

import com.movies.movie_theater_system.entity.Theatre;
import com.movies.movie_theater_system.service.TheatreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/theatres")
public class TheatreController {

    private final TheatreService theatreService;

    public TheatreController(TheatreService theatreService) {
        this.theatreService = theatreService;
    }

    @GetMapping
    public String listTheatres(Model model, @RequestParam(required = false) String city) {
        List<Theatre> theatres = theatreService.findAll();
        if (city != null && !city.isBlank()) {
            theatres = theatreService.searchByCity(city);
            model.addAttribute("city", city);
        }
        model.addAttribute("theatres", theatres);
        return "theatres";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("theatre", new Theatre());
        return "add-theatre";
    }

    @PostMapping("/save")
    public String saveTheatre(@Valid @ModelAttribute("theatre") Theatre theatre, BindingResult result) {
        if (result.hasErrors()) {
            return "add-theatre";
        }
        theatreService.save(theatre);
        return "redirect:/theatres";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("theatre", theatreService.findById(id));
        return "add-theatre";
    }

    @GetMapping("/delete/{id}")
    public String deleteTheatre(@PathVariable Long id) {
        theatreService.deleteById(id);
        return "redirect:/theatres";
    }
}
