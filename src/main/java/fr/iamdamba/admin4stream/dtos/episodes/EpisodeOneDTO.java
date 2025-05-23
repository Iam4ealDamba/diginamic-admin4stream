package fr.iamdamba.admin4stream.dtos.episodes;

import fr.iamdamba.admin4stream.entities.EpisodeEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EpisodeOneDTO {
    private Long id;
    private String title;
    private String description;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;


    // ----------------------
    // Builder
    // ----------------------
    public static EpisodeOneDTO build(EpisodeEntity episodeEntity) {
        EpisodeOneDTO episodeOneDTO = new EpisodeOneDTO();
        episodeOneDTO.setId(episodeEntity.getId());
        episodeOneDTO.setTitle(episodeEntity.getTitle());
        episodeOneDTO.setDescription(episodeEntity.getDescription());
        episodeOneDTO.setDuration(episodeEntity.getDuration());
        episodeOneDTO.setYear(episodeEntity.getYear());
        episodeOneDTO.setRating(episodeEntity.getRating());
        episodeOneDTO.setImage(episodeEntity.getImage());
        return episodeOneDTO;
    }
}
