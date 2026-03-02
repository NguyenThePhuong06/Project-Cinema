package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/admin")
    public String admin() {
        return "admin/admin";
    }

    @GetMapping("/admin/manager")
    public String managers() {
        return "admin/manager";
    }

    @GetMapping("/admin/schedule")
    public String schedule() {
        return "admin/schedule";
    }

    @GetMapping("/admin/bookings")
    public String bookings() {
        return "admin/bookings";
    }

    @GetMapping("/user")
    public String user() {
        return "user/user";
    }

    @GetMapping("/user/movie")
    public String movie() {
        return "user/movie";
    }

    @GetMapping("/user/schedule")
    public String schedule1() {
        return "user/schedule";
    }

    @GetMapping("/user/account")
    public String account() {
        return "user/account";
    }

    @GetMapping("/user/booking")
    public String booking() {
        return "user/booking";
    }

    @GetMapping("/user/payment")
    public String paymentPage() {
        return "user/payment";
    }

    @GetMapping("/user/movies")
    public String movies() {
        return "user/movies";
    }

    @GetMapping("/movie")
    public String moviePage() {
        return "movie"; // movie.html
    }
}