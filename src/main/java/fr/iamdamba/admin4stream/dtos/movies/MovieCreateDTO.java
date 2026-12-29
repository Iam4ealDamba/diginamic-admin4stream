package fr.iamdamba.admin4stream.dtos.movies;

import fr.iamdamba.admin4stream.entities.GenreEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

public record MovieCreateDTO(String title,
                             String description,
                             Integer duration,
                             Integer year,
                             Double rating,
                             String image,
                             List<GenreEntity> relatedGenres) {

}
