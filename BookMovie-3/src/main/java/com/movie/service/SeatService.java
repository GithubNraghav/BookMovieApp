
package com.movie.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.Seat;
import com.movie.repository.SeatRepo;

@Service
public class SeatService {

    @Autowired
    private SeatRepo seatRepo;

    public Seat addSeat(Seat seat) {
        return seatRepo.save(seat);
    }

    public List<Seat> getAllSeats() {
        return seatRepo.findAll();
    }

}