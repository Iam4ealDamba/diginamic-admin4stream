package fr.iamdamba.admin4stream.dtos.genres;

import fr.iamdamba.admin4stream.entities.GenreEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GenreOneDTO {
    private Long id;
    private String name;

    // ----------------------
    // ToString
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("name", name);
        return json.toString();
    }


    // ----------------------
    // Build
    // ----------------------
    public static GenreOneDTO build(GenreEntity genreEntity) {
        GenreOneDTO dto = new GenreOneDTO();
        dto.setId(genreEntity.getId());
        dto.setName(genreEntity.getName());
        return dto;
    }
}
