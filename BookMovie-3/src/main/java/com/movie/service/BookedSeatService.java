package com.movie.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.BookedSeat;
import com.movie.repository.BookedSeatRepo;

@Service
public class BookedSeatService {

    @Autowired
    private BookedSeatRepo bookedSeatRepo;

    // save booked seat
    public BookedSeat saveBookedSeat(BookedSeat seat) {
        return bookedSeatRepo.save(seat);
    }

    // get all booked seats
    public List<BookedSeat> getAllBookedSeats() {
        return bookedSeatRepo.findAll();
    }

    // get booked seat by id
    public BookedSeat getBookedSeatById(Long id) {
        return bookedSeatRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booked seat not found"));
    }

    // delete booked seat
    public void deleteBookedSeat(Long id) {
        bookedSeatRepo.deleteById(id);
    }

}