package fr.iamdamba.admin4stream.dtos.episodes;

import fr.iamdamba.admin4stream.dtos.seasons.SeasonOneDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EpisodeCreateDTO {
    private String title;
    private String description;
    private Integer number;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;
    private SeasonOneDto season;
}
