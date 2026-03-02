package com.example.demo.controller;

import com.example.demo.dto.MovieRequest;
import com.example.demo.entity.Movie;
import com.example.demo.entity.MovieStatus;
import com.example.demo.repository.MovieRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieRepository movieRepository;

    // Thư mục lưu ảnh poster (trong static để truy cập được từ browser)
    private static final String UPLOAD_DIR = "src/main/resources/static/css/image/posters/";

    public MovieController(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
        // Tạo thư mục nếu chưa có
        new File(UPLOAD_DIR).mkdirs();
    }

    // ===== UPLOAD ẢNH POSTER =====
    @PostMapping("/upload-poster")
    public ResponseEntity<?> uploadPoster(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Vui lòng chọn file ảnh");
        }

        // Chỉ cho phép ảnh
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            return ResponseEntity.badRequest().body("Chỉ chấp nhận file ảnh");
        }

        try {
            // Tạo tên file duy nhất để tránh trùng
            String originalName = file.getOriginalFilename();
            String ext = originalName != null && originalName.contains(".")
                    ? originalName.substring(originalName.lastIndexOf("."))
                    : ".jpg";
            String fileName = UUID.randomUUID() + ext;

            Path path = Paths.get(UPLOAD_DIR + fileName);
            Files.write(path, file.getBytes());

            // Trả về URL để lưu vào database
            String url = "/css/image/posters/" + fileName;
            return ResponseEntity.ok(url);

        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Lỗi khi upload ảnh");
        }
    }

    // ===== LẤY TẤT CẢ PHIM =====
    @GetMapping
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // ===== THÊM PHIM =====
    @PostMapping
    public ResponseEntity<?> addMovie(@RequestBody MovieRequest request) {
        Movie movie = new Movie();
        movie.setName(request.getName());
        movie.setGenre(request.getGenre());
        movie.setRating(request.getRating());
        movie.setDuration(request.getDuration());
        movie.setDescription(request.getDescription());
        movie.setStatus(MovieStatus.valueOf(request.getStatus()));
        movie.setPosterUrl(request.getPosterUrl()); // lưu URL poster

        movieRepository.save(movie);
        return ResponseEntity.ok("Add movie success");
    }

    // ===== XÓA PHIM =====
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id) {
        if (!movieRepository.existsById(id)) {
            return ResponseEntity.badRequest().body("Movie not found");
        }
        movieRepository.deleteById(id);
        return ResponseEntity.ok("Delete movie success");
    }

    // ===== CẬP NHẬT PHIM =====
    @PutMapping("/{id}")
    public ResponseEntity<?> updateMovie(@PathVariable Long id, @RequestBody MovieRequest request) {
        return movieRepository.findById(id)
                .map(movie -> {
                    movie.setName(request.getName());
                    movie.setGenre(request.getGenre());
                    movie.setRating(request.getRating());
                    movie.setDuration(request.getDuration());
                    movie.setDescription(request.getDescription());
                    movie.setStatus(MovieStatus.valueOf(request.getStatus()));
                    if (request.getPosterUrl() != null && !request.getPosterUrl().isEmpty()) {
                        movie.setPosterUrl(request.getPosterUrl());
                    }
                    movieRepository.save(movie);
                    return ResponseEntity.ok("Update success");
                })
                .orElse(ResponseEntity.badRequest().body("Movie not found"));
    }

    // ===== LẤY PHIM THEO ID =====
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        return movieRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}