package fr.iamdamba.admin4stream.dtos.genres;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GenreCreateDTO {
    private String name;

    // ----------------------
    // ToString
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        return json.toString();
    }
}
