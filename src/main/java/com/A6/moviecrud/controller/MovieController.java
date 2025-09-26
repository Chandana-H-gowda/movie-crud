package com.A6.moviecrud.controller;

import java.lang.ProcessBuilder.Redirect;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.A6.moviecrud.entity.Movie;
import com.A6.moviecrud.repository.MovieRepository;

@Controller
public class MovieController {

	@Autowired
	MovieRepository repository;

	@GetMapping("/")
	public String loadMain() {
		return "main";
	}

	@GetMapping("/insert")
	public String loadInsertForm() {
		return "insert";
	}

	@PostMapping("/insert")
	public String saveRecord(Movie movie, ModelMap map) {
		repository.save(movie);
		map.put("message", "Movie Added Success");
		return "main";
	}

	@GetMapping("/fetch")
	public String fetch(ModelMap map) {
		List<Movie> movies = repository.findAll();
		if (movies.isEmpty()) {
			map.put("message", "No Records Present");
			return "main";
		}
		map.put("movies", movies);
		return "fetch";
	}
	@GetMapping("/delete")
	public String removeById (@RequestParam long id, ModelMap map)
	{
		repository.deleteById(id);
		map.put("message", " record delete");
		return fetch(map);
	}
	
	@GetMapping("/update")
	public String updatingRecords(@RequestParam long id, ModelMap map)
	{
		Optional<Movie> o=repository.findById(id);
		map.put("movie",o.get());
		return "update" ;
	}
	@PostMapping("/update")
	public String updatedmovie(@RequestParam long id, Movie movie)
	{
		repository.save(movie);
		return "Redirect/fetch";
	}
}
