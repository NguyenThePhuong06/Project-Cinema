package com.example.demo.repository;

import com.example.demo.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUsername(String username);

    List<Booking> findByMovieIdAndDateAndTimeAndStatus(Long movieId, String date, String time, String status);

    List<Booking> findByMovieIdAndDateAndTime(Long movieId, String date, String time);
}