package fr.iamdamba.admin4stream.dtos.episodes;

import fr.iamdamba.admin4stream.entities.EpisodeEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EpisodeOneDTO {
    private Long id;
    private String title;
    private String description;
    private Integer number;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;

    // ----------------------
    // ToString
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("title", title);
        json.put("description", description);
        json.put("number", number);
        json.put("duration", duration);
        json.put("year", year);
        json.put("rating", rating);
        json.put("image", image);
        return json.toString();
    }


    // ----------------------
    // Builder
    // ----------------------
    public static EpisodeOneDTO build(EpisodeEntity episodeEntity) {
        EpisodeOneDTO episodeOneDTO = new EpisodeOneDTO();
        episodeOneDTO.setId(episodeEntity.getId());
        episodeOneDTO.setTitle(episodeEntity.getTitle());
        episodeOneDTO.setDescription(episodeEntity.getDescription());
        episodeOneDTO.setNumber(episodeEntity.getNumber());
        episodeOneDTO.setDuration(episodeEntity.getDuration());
        episodeOneDTO.setYear(episodeEntity.getYear());
        episodeOneDTO.setRating(episodeEntity.getRating());
        episodeOneDTO.setImage(episodeEntity.getImage());
        return episodeOneDTO;
    }
}
