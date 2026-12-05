package com.alpha.theaterservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.theaterservice.dto.MovieDto;
import com.alpha.theaterservice.dto.ResponseStructure;
import com.alpha.theaterservice.entity.Movie;
import com.alpha.theaterservice.exception.MovieAlreadyExistException;
import com.alpha.theaterservice.exception.MovieNotFoundException;
import com.alpha.theaterservice.repository.MovieRepository;

@Service
public class AdminService {
	@Autowired
	private MovieRepository movieRepository;
	
	//create
	public ResponseEntity<ResponseStructure<Movie>> registerMovie(MovieDto movieDto) {
		Optional<Movie> movieOptional=movieRepository.findByTitle(movieDto.getTitle());
		
		if (movieOptional.isPresent()) { 
			throw new MovieAlreadyExistException();
		}
		Movie newMovie=new Movie();
		newMovie.setTitle(movieDto.getTitle());
		newMovie.setDescription(movieDto.getDescription());
		newMovie.setDuration(movieDto.getDuration());
		newMovie.setCast(movieDto.getCast());
		newMovie.setLanguage(movieDto.getLanguage());
		
		Movie savedMovie=movieRepository.save(newMovie);
		
		ResponseStructure<Movie> responseStructure = new ResponseStructure<>();

		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("NEW THEATER CREATED SUCCESSFULLY");
		responseStructure.setData(savedMovie);

		return new ResponseEntity<ResponseStructure<Movie>>(responseStructure, HttpStatus.CREATED);
	}

	//find
	public ResponseEntity<ResponseStructure<Movie>> findMovie(String title) {
		
		Movie movie = movieRepository.findByTitle(title).orElseThrow(() -> new MovieNotFoundException());
		
		ResponseStructure<Movie> rs=new ResponseStructure<Movie>();
		
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Movie Found  ");
		rs.setData(movie);

		return new ResponseEntity<ResponseStructure<Movie>>(rs, HttpStatus.FOUND);
	}

	public ResponseEntity<ResponseStructure<Movie>> deleteMovie(String title) {
		
		Movie movie = movieRepository.findByTitle(title).orElseThrow(() -> new MovieNotFoundException());
		
		movieRepository.delete(movie);
		
		ResponseStructure<Movie> rs=new ResponseStructure<Movie>();
		
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Movie Deleted Successfully");
		rs.setData(movie);

		return new ResponseEntity<ResponseStructure<Movie>>(rs, HttpStatus.OK);
	}
	
	//find all movies
	public ResponseEntity<ResponseStructure<List<Movie>>> findAllMovies() {

	    List<Movie> movies = movieRepository.findAll();

	    ResponseStructure<List<Movie>> rs = new ResponseStructure<>();

	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("All Movies Found Successfully");
	    rs.setData(movies);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Movie>> updateMovie(MovieDto movieDto) {

	    Movie movie = movieRepository.findById(movieDto. getId() ).orElseThrow(() -> new MovieNotFoundException());

	    movie.setTitle(movieDto.getTitle());
	    movie.setDescription(movieDto.getDescription());
	    movie.setCast(movieDto.getCast());
	    movie.setDuration(movieDto.getDuration());
	    movie.setLanguage(movieDto.getLanguage());

	    movieRepository.save(movie);

	    ResponseStructure<Movie> rs = new ResponseStructure<>();

	    rs.setStatusCode(HttpStatus.OK.value());
	    rs.setMessage("Movie Updated Successfully");
	    rs.setData(movie);

	    return new ResponseEntity<>(rs, HttpStatus.OK);
	}

}
