package fr.iamdamba.admin4stream.dtos.movies;

import fr.iamdamba.admin4stream.entities.GenreEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MovieCreateDTO {
    private String title;
    private String description;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;
    private List<GenreEntity> relatedGenres = null;
}
