package com.alpha.theaterservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.theaterservice.entity.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer>{

	Optional<Movie> findByTitle(String title);

	List<Movie> findByTitleContainingIgnoreCase(String title);

	Optional<Movie> findByTitleIgnoreCase(String title);

}
