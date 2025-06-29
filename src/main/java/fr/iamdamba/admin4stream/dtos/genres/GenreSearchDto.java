package fr.iamdamba.admin4stream.dtos.genres;

import lombok.Data;

@Data
public class GenreSearchDto {
    private String query;
    private int limit = 10;
    private int offset = 0;
}
