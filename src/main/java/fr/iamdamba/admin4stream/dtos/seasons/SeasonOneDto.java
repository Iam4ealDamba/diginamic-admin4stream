package fr.iamdamba.admin4stream.dtos.seasons;

import fr.iamdamba.admin4stream.dtos.episodes.EpisodeOneDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowOneDTO;
import fr.iamdamba.admin4stream.entities.SeasonEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeasonOneDto {
    public Long id;
    public Integer number;
    public String title;
    public String description;
    public List<EpisodeOneDTO> episodes;

    // ----------------------
    // To String
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();


        json.put("id", id);
        json.put("number", number);
        json.put("title", title);
        json.put("description", description);
        return json.toString();
    }

    // ----------------------
    // Build
    // ----------------------
    public static SeasonOneDto build(SeasonEntity seasonEntity) {
        SeasonOneDto seasonOneDto = new SeasonOneDto();
        seasonOneDto.setId(seasonEntity.getId());
        seasonOneDto.setNumber(seasonEntity.getNumber());
        seasonOneDto.setTitle(seasonEntity.getTitle());
        seasonOneDto.setDescription(seasonEntity.getDescription());
        seasonOneDto.setEpisodes(seasonEntity.getEpisodesList().stream().map(EpisodeOneDTO::build).toList());
        return seasonOneDto;
    }
}
