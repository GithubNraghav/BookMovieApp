package com.movie.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie.entity.AddShow;
import com.movie.entity.BookedSeat;
import com.movie.entity.Booking;
import com.movie.entity.Movie;
import com.movie.entity.PaymentOrder;
import com.movie.entity.Theater;
import com.movie.entity.User;
import com.movie.repository.AddMovieRepo;
import com.movie.repository.AddShowRepo;
import com.movie.repository.AddTheaterRepo;
import com.movie.repository.BookingRepo;
import com.movie.repository.UserRepo;
import com.razorpay.RazorpayException;

@Service
public class BookingService {

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private AddMovieRepo movieRepo;

    @Autowired
    private AddTheaterRepo theaterRepo;

    @Autowired
    private AddShowRepo showRepo;

    @Autowired
    private RazorpayService paymentOrderService;

    // create booking and Razorpay payment order
    public PaymentOrder createBookingWithPayment(Long userId, Long movieId, Long theaterId, Long showId, Booking booking) throws RazorpayException {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Movie movie = movieRepo.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        Theater theater = theaterRepo.findById(theaterId)
                .orElseThrow(() -> new RuntimeException("Theater not found"));

        AddShow show = showRepo.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        booking.setUser(user);
        booking.setMovie(movie);
        booking.setTheater(theater);
        booking.setShow(show);

        // calculate total price
        double pricePerSeat = show.getPrice();
        int seatCount = booking.getBookedSeats().size();

        booking.setTotalPrice(pricePerSeat * seatCount);
        booking.setBookingTime(LocalDateTime.now().toString());

        for (BookedSeat seat : booking.getBookedSeats()) {
            seat.setBooking(booking);
        }

        Booking savedBooking = bookingRepo.save(booking);

        // create payment order
        PaymentOrder paymentOrder = new PaymentOrder();
        paymentOrder.setBooking(savedBooking);
        paymentOrder.setAmount(savedBooking.getTotalPrice());
        paymentOrder.setEmail(user.getEmail());
        paymentOrder.setOrderTime(LocalDateTime.now().toString());
        
        PaymentOrder placedPaymentOrder = paymentOrderService.placeOrder(paymentOrder);
        
        return placedPaymentOrder;
        
    }

    // get all bookings
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    // get booking by id
    public Booking getBookingById(Long id) {
        return bookingRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    // delete booking
    public void deleteBooking(Long id) {
        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        bookingRepo.delete(booking);
    }
}  