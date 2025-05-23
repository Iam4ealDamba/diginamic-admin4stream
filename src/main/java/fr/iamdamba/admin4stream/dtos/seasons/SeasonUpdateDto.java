package fr.iamdamba.admin4stream.dtos.seasons;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeasonUpdateDto {
    private Integer number;
    private String title;
    private String description;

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
