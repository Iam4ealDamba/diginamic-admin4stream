package fr.iamdamba.admin4stream.dtos.genres;

import fr.iamdamba.admin4stream.entities.Genre;

public class GenreOneDTO {
    private Long id;
    private String name;

    public GenreOneDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // ----------------------
    // Build
    // ----------------------
    public static GenreOneDTO build(Genre genre) {
        GenreOneDTO dto = new GenreOneDTO();
        dto.setId(genre.getId());
        dto.setName(genre.getName());
        return dto;
    }
}
