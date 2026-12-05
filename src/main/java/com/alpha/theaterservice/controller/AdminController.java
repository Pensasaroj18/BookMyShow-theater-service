package com.alpha.theaterservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.theaterservice.dto.MovieDto;
import com.alpha.theaterservice.dto.ResponseStructure;
import com.alpha.theaterservice.entity.Movie;
import com.alpha.theaterservice.service.AdminService;

import jakarta.validation.Valid;

@RestController
public class AdminController {
	@Autowired
	private AdminService adminService;
	
	@PostMapping("/admin/registerMovie")
	public ResponseEntity<ResponseStructure<Movie>> registerMovie(@Valid @RequestBody MovieDto movieDto) {
		
		return adminService.registerMovie(movieDto);
	}
	
	@GetMapping("/admin/findMovie")
	public ResponseEntity<ResponseStructure<Movie>> findMovie(@RequestParam String title) {
		
		return adminService.findMovie(title);
	}
	
	@GetMapping("/admin/findAllMovies")
	public ResponseEntity<ResponseStructure<List<Movie>>> findAllMovies() {

	    return adminService.findAllMovies();
	}
	
	@DeleteMapping("/admin/deleteMovie")
	public ResponseEntity<ResponseStructure<Movie>> deleteMovie(@RequestParam String title) {
		
		return adminService.deleteMovie(title);
	}
	
	@PutMapping("/admin/Movie/update")
	public ResponseEntity<ResponseStructure<Movie>> updateMovie(@Valid @RequestBody MovieDto movieDto) {
		
		return adminService.updateMovie(movieDto);
	}
	
}
