    package com.moviereview.model;

    import jakarta.persistence.*;
    import java.time.LocalDate;
    import lombok.*;


    @Entity
    @Table(name = "movies")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Movie {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(unique = true, nullable = false, length = 50)
        private String movieId;   // IMDb / custom ID

        @Column(nullable = false)
        private String title;

        @Column(length = 255)
        private String director;

        @Column(length = 100)
        private String genre;

        @Column(name = "release_date")
        private LocalDate releaseDate;

        @Column(length = 500)
        private String posterUrl;

        @Column(columnDefinition = "TEXT")
        private String description;
    }
