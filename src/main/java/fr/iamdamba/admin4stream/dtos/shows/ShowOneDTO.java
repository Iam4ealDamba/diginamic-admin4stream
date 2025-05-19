package fr.iamdamba.admin4stream.dtos.shows;

import fr.iamdamba.admin4stream.entities.Show;

public class ShowOneDTO {
    private Long id;
    private String title;
    private String description;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;

    public ShowOneDTO() {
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

    // ----------------------
    // Build
    // ----------------------
    public static ShowOneDTO build(Show show) {
        ShowOneDTO dto = new ShowOneDTO();
        dto.setId(show.getId());
        dto.setTitle(show.getTitle());
        dto.setDescription(show.getDescription());
        dto.setDuration(show.getDuration());
        dto.setYear(show.getYear());
        dto.setRating(show.getRating());
        dto.setImage(show.getImage());
        return dto;
    }
}
