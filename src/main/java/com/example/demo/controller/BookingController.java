package com.example.demo.controller;

import com.example.demo.entity.Booking;
import com.example.demo.repository.BookingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @PostMapping("/add")
    public ResponseEntity<Booking> addBooking(@RequestBody Booking booking) {
        booking.setStatus("PENDING");
        Booking saved = bookingRepository.save(booking);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        return bookingRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{username}")
    public List<Booking> getBookingByUsername(@PathVariable String username) {
        return bookingRepository.findByUsername(username);
    }

    // Lấy danh sách ghế đã đặt theo phim + ngày + giờ
    @GetMapping("/booked-seats")
    public List<String> getBookedSeats(
            @RequestParam Long movieId,
            @RequestParam String date,
            @RequestParam String time) {
        return bookingRepository.findByMovieIdAndDateAndTime(movieId, date, time)
                .stream()
                .map(b -> b.getSeat())
                .collect(java.util.stream.Collectors.toList());
    }

    // Admin xem danh sách đặt vé theo phim + suất chiếu (chỉ lấy vé đã thanh toán - PAID)
    @GetMapping("/admin/search")
    public List<Booking> getBookingsByMovieAndSchedule(
            @RequestParam Long movieId,
            @RequestParam String date,
            @RequestParam String time) {
        return bookingRepository.findByMovieIdAndDateAndTimeAndStatus(movieId, date, time, "PAID");
    }
}