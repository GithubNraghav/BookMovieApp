package com.movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.entity.Movie;
import java.util.List;
import java.util.Optional;


public interface AddMovieRepo extends JpaRepository<Movie, Long>
{

}
