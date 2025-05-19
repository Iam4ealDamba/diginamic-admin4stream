package fr.iamdamba.admin4stream.dtos.movies;

import fr.iamdamba.admin4stream.entities.Movie;

public class MovieOneDTO {
    private Long id;
    private String title;
    private String description;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;
    private String trailer;

    public MovieOneDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getTrailer() {
        return trailer;
    }

    public void setTrailer(String trailer) {
        this.trailer = trailer;
    }

    // ----------------------
    // Build
    // ----------------------
    public static MovieOneDTO build(Movie movie) {
        MovieOneDTO dto = new MovieOneDTO();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setDescription(movie.getDescription());
        dto.setDuration(movie.getDuration());
        dto.setYear(movie.getYear());
        dto.setRating(movie.getRating());
        dto.setImage(movie.getImage());
        return dto;
    }
}
