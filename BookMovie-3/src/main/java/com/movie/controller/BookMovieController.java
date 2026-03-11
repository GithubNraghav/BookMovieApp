package com.movie.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.movie.entity.*;
import com.movie.service.*;
import com.razorpay.RazorpayException;

@RestController
@RequestMapping("/book")
@CrossOrigin(origins = "http://localhost:5173/")
public class BookMovieController {

    @Autowired
    private AddMovieService movieService;

    @Autowired
    private TheaterService theaterService;

    @Autowired
    private AddShowService showService;

    @Autowired
    private UserService userService;

    @Autowired
    private SeatService seatService;

    @Autowired
    private BookingService bookingService;

    @Autowired
    private RazorpayService razorpayService;
    
    @Autowired
    private VerifyService verifyService;

  
    //
    @PostMapping("/login")
    public String login(@RequestBody VerifyAccount accountinfo) {

        return verifyService.verifyUser(
                accountinfo.getUsername(),
                accountinfo.getPassword()
        );
    }
    

    // USER
    @PostMapping("/addusers")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @GetMapping("/getusers")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    // MOVIE
    @PostMapping("/addmovie")
    public Movie addMovie(@RequestBody Movie movie) {
        return movieService.addMovie(movie);
    }

    @GetMapping("/getmovies")
    public List<Movie> getMovies() {
        return movieService.getAllMovies();
    }

    // THEATER
    @PostMapping("/addtheaters")
    public Theater addTheater(@RequestBody Theater theater) {
        return theaterService.addTheater(theater);
    }

    @GetMapping("/gettheaters")
    public List<Theater> getTheaters() {
        return theaterService.getAllTheaters();
    }

    // SHOW
    @PostMapping("/addshows/{movieId}/{theaterId}")
    public AddShow addShow(@PathVariable Long movieId,
                           @PathVariable Long theaterId,
                           @RequestBody AddShow show) {

        return showService.addShow(movieId, theaterId, show);
    }

    @GetMapping("/getshows")
    public List<AddShow> getShows() {
        return showService.getAllShows();
    }

    // SEATS
    @PostMapping("/addseats")
    public Seat addSeat(@RequestBody Seat seat) {
        return seatService.addSeat(seat);
    }

    @GetMapping("/getseats")
    public List<Seat> getSeats() {
        return seatService.getAllSeats();
    }

    // BOOKING + PAYMENT ORDER
    @PostMapping("/booking/{userId}/{movieId}/{theaterId}/{showId}")
    public PaymentOrder createBooking(@PathVariable Long userId,
                                      @PathVariable Long movieId,
                                      @PathVariable Long theaterId,
                                      @PathVariable Long showId,
                                      @RequestBody Booking booking) throws RazorpayException {

        return bookingService.createBookingWithPayment(userId, movieId, theaterId, showId, booking);
    }

    // CONFIRM PAYMENT
    @PostMapping("/payment/confirm")
    public PaymentOrder confirmPayment(@RequestParam String razorpayOrderId,
                                       @RequestParam String razorpayPaymentId) {

        return razorpayService.confirmPayment(razorpayOrderId, razorpayPaymentId);
    }

}