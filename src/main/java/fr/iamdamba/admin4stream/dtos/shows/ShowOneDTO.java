package fr.iamdamba.admin4stream.dtos.shows;

import fr.iamdamba.admin4stream.dtos.seasons.SeasonOneDto;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.entities.ShowEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ShowOneDTO {
    private Long id;
    private String title;
    private String description;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;
    private List<String> relatedGenres = new ArrayList<>();
    private List<SeasonOneDto> seasons = new ArrayList<>();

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
        json.put("relatedGenres", relatedGenres != null ? relatedGenres : new JSONArray());
        return json.toString();
    }

    // ----------------------
    // Build
    // ----------------------
    public static ShowOneDTO build(ShowEntity showEntity) {
        ShowOneDTO dto = new ShowOneDTO();
        dto.setId(showEntity.getId());
        dto.setTitle(showEntity.getTitle());
        dto.setDescription(showEntity.getDescription());
        dto.setDuration(showEntity.getDuration());
        dto.setYear(showEntity.getYear());
        dto.setRating(showEntity.getRating());
        dto.setImage(showEntity.getImage());

        if (showEntity.getRelatedGenreEntities() != null) {
            dto.setRelatedGenres(showEntity.getRelatedGenreEntities().stream()
                    .map(GenreEntity::getName).toList());
        }
        if (showEntity.getSeasonEntities() != null) {
            dto.setSeasons(showEntity.getSeasonEntities().stream().map(SeasonOneDto::build).collect(Collectors.toList()));
        }
        return dto;
    }
}
