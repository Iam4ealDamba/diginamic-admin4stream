package fr.iamdamba.admin4stream.dtos.episodes;

import fr.iamdamba.admin4stream.entities.Episode;

public class EpisodeOneDTO {
    private Long id;
    private String title;
    private String description;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;

    public EpisodeOneDTO() {
    }

    // ----------------------
    // Getters
    // ----------------------
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Integer getDuration() {
        return duration;
    }

    public Integer getYear() {
        return year;
    }

    public Double getRating() {
        return rating;
    }

    public String getImage() {
        return image;
    }

    // ----------------------
    // Setters
    // ----------------------
    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public void setImage(String image) {
        this.image = image;
    }

    // ----------------------
    // Builder
    // ----------------------
    public static EpisodeOneDTO build(Episode episode) {
        EpisodeOneDTO episodeOneDTO = new EpisodeOneDTO();
        episodeOneDTO.setId(episode.getId());
        episodeOneDTO.setTitle(episode.getTitle());
        episodeOneDTO.setDescription(episode.getDescription());
        episodeOneDTO.setDuration(episode.getDuration());
        episodeOneDTO.setYear(episode.getYear());
        episodeOneDTO.setRating(episode.getRating());
        episodeOneDTO.setImage(episode.getImage());
        return episodeOneDTO;
    }
}
