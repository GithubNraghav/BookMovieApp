package com.movie.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.AddShow;
import com.movie.entity.Movie;
import com.movie.entity.Theater;
import com.movie.repository.AddMovieRepo;
import com.movie.repository.AddShowRepo;
import com.movie.repository.AddTheaterRepo;

@Service
public class AddShowService {

    @Autowired
    private AddShowRepo showRepo;

    @Autowired
    private AddMovieRepo movieRepo;

    @Autowired
    private AddTheaterRepo theaterRepo;

    public AddShow addShow(Long movieId, Long theaterId, AddShow show) {

        Movie movie = movieRepo.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        Theater theater = theaterRepo.findById(theaterId)
                .orElseThrow(() -> new RuntimeException("Theater not found"));

        show.setMovie(movie);
        show.setTheater(theater);

        return showRepo.save(show);
    }

    public List<AddShow> getAllShows() {
        return showRepo.findAll();
    }

    public AddShow getShowById(Long id) {
        return showRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));
    }
}