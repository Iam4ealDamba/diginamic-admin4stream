package fr.iamdamba.admin4stream.dtos.movies;

import fr.iamdamba.admin4stream.dtos.genres.GenreOneDTO;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.entities.MovieEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MovieOneDTO {
    private Long id;
    private String title;
    private String description;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;
    private String trailer;
    private List<String> relatedGenres;

    // ----------------------
    // ToString
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("title", title);
        json.put("description", description);
        json.put("duration", duration);
        json.put("year", year);
        json.put("rating", rating);
        json.put("image", image);
        json.put("relatedGenres", new JSONArray(relatedGenres));
        return json.toString();
    }


    // ----------------------
    // Build
    // ----------------------
    public static MovieOneDTO build(MovieEntity movieEntity) {
        MovieOneDTO dto = new MovieOneDTO();
        dto.setId(movieEntity.getId());
        dto.setTitle(movieEntity.getTitle());
        dto.setDescription(movieEntity.getDescription());
        dto.setDuration(movieEntity.getDuration());
        dto.setYear(movieEntity.getYear());
        dto.setRating(movieEntity.getRating());
        dto.setImage(movieEntity.getImage());

        // Convert List<GenreEntity> to List<String> of genre names
        if (movieEntity.getRelatedGenreEntities() != null) {
            dto.setRelatedGenres(movieEntity.getRelatedGenreEntities().stream()
                    .map(genre -> genre.getName())  // or any other property that contains the genre name
                    .collect(Collectors.toList()));
        } else {
            dto.setRelatedGenres(new ArrayList<>());
        }
        return dto;
    }
}
