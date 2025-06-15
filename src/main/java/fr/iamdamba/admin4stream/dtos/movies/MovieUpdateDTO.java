package fr.iamdamba.admin4stream.dtos.movies;

import fr.iamdamba.admin4stream.dtos.genres.GenreOneDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieUpdateDTO {
    private String title;
    private String description;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;
    private List<GenreOneDTO> relatedGenres;
}
