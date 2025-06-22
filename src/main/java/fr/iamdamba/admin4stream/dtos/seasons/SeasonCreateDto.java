package fr.iamdamba.admin4stream.dtos.seasons;

import fr.iamdamba.admin4stream.dtos.shows.ShowOneDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SeasonCreateDto {
    private Integer number;
    private String title;
    private String description;
    private ShowOneDTO show;

    // ----------------------
    // To String
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("number", number);
        json.put("title", title);
        json.put("description", description);
        return json.toString();
    }
}
