package fr.iamdamba.admin4stream.dtos.genres;

import fr.iamdamba.admin4stream.entities.GenreEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GenreOneDTO {
    private Long id;
    private String name;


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
