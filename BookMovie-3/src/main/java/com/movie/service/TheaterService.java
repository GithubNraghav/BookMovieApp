package com.movie.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.Theater;
import com.movie.repository.AddTheaterRepo;

@Service
public class TheaterService {

    @Autowired
    private AddTheaterRepo theaterRepo;

    public Theater addTheater(Theater theater) {
        return theaterRepo.save(theater);
    }

    public List<Theater> getAllTheaters() {
        return theaterRepo.findAll();
    }

    public Theater getTheaterById(Long id) {
        return theaterRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Theater not found"));
    }

    public void deleteTheater(Long id) {
        theaterRepo.deleteById(id);
    }
}