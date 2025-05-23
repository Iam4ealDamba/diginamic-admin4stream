package fr.iamdamba.admin4stream.dtos.movies;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovieSearchDto {
    private String query = "";
    private String genreToFilter = "";
    private int limit = 10;
    private int offset = 0;
}
