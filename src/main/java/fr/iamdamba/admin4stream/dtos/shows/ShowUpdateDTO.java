package fr.iamdamba.admin4stream.dtos.shows;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShowUpdateDTO {
    private String title;
    private String description;
    private Integer duration;
    private Integer year;
    private Double rating;
    private String image;

}
