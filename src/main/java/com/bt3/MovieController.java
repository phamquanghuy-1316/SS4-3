package com.bt3;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    static class Movie {
        private String movieId;
        private String title;
        private String genre;
        private double rating;

        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId;
            this.title = title;
            this.genre = genre;
            this.rating = rating;
        }

        // Getters & setters
        public String getMovieId() { return movieId; }
        public void setMovieId(String movieId) { this.movieId = movieId; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getGenre() { return genre; }
        public void setGenre(String genre) { this.genre = genre; }

        public double getRating() { return rating; }
        public void setRating(double rating) { this.rating = rating; }
    }

    private List<Movie> movies = Arrays.asList(
            new Movie("M001", "Inception", "Sci-Fi", 8.8),
            new Movie("M002", "Parasite", "Drama", 8.6),
            new Movie("M003", "Interstellar", "Sci-Fi", 8.7)
    );

    // Tình huống A: Xem chi tiết phim theo ID
    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {
        return movies.stream()
                .filter(m -> m.getMovieId().equals(movieId))
                .findFirst()
                .orElse(null);
    }

    // Tình huống B: Lọc danh sách phim theo genre
    @GetMapping
    public List<Movie> getMoviesByGenre(@RequestParam(required = false) String genre) {
        if (genre == null) {
            return movies; // nếu không truyền genre thì trả về toàn bộ
        }
        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .toList();
    }
}

//| Tiêu chí | @PathVariable | @RequestParam |
//| --- | --- | --- |
//| **Vị trí trên URL** | Nằm trong **segment** của đường dẫn, ví dụ: ``/movies/M001``. | Nằm trong **query string**, ví dụ: ``/movies?genre=Sci-Fi``. |
//| **Mục đích sử dụng** | Dùng để chỉ định **định danh duy nhất** của một tài nguyên (ID, key). | Dùng để truyền **tham số lọc, tìm kiếm, tùy chọn**. |
//| **Ví dụ thực tế** | ``/users/123`` → lấy thông tin user có ID = 123. | ``/users?role=admin`` → lấy danh sách user có role = admin. |

//Tình huống A (xem chi tiết phim theo ID): dùng @PathVariable vì movieId là định danh duy nhất của tài nguyên.
//
//Tình huống B (lọc theo thể loại): dùng @RequestParam vì genre là tham số lọc, không phải định danh.
//
//Không thể hoán đổi cho nhau vì:
//
//Nếu dùng query param cho ID (/movies?movieId=M001), URL sẽ không chuẩn RESTful (ID nên nằm trong path).
//
//Nếu dùng path variable cho filter (/movies/Sci-Fi), sẽ gây nhầm lẫn vì trông giống như đang truy cập một tài nguyên cụ thể chứ không phải lọc danh sách.

