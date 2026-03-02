package com.example.demo.controller;

import com.example.demo.dto.PaymentRequest;
import com.example.demo.entity.Booking;
import com.example.demo.entity.Payment;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.PaymentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    // ✅ KHAI BÁO REPOSITORY Ở ĐÂY
    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    // ✅ CONSTRUCTOR INJECTION
    public PaymentController(PaymentRepository paymentRepository,
                             BookingRepository bookingRepository) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
    }

    @PostMapping
    public ResponseEntity<?> pay(@RequestBody PaymentRequest request) {

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElse(null);

        if (booking == null) {
            return ResponseEntity.badRequest().body("Booking not found");
        }

        if (!"PENDING".equals(booking.getStatus())) {
            return ResponseEntity.badRequest()
                    .body("Vé không hợp lệ hoặc đã thanh toán");
        }

        String method = request.getMethod();

        booking.setStatus("PAID");
        bookingRepository.save(booking);

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setMethod(method);
        payment.setStatus("SUCCESS");
        payment.setPaidAt(LocalDateTime.now());

        paymentRepository.save(payment);

        return ResponseEntity.ok(payment);
    }
}