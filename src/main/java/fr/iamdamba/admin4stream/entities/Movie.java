package fr.iamdamba.admin4stream.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

import java.util.List;

/**
 * Represented a movie object
 */
@Entity
@Table(name = "movies")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "mov_title", nullable = false, unique = true)
    private String title;
    @Column(name = "mov_description")
    private String description;
    @Column(name = "mov_duration")
    private Integer duration;
    @Column(name = "mov_year")
    private Integer year;
    @Column(name = "mov_rating")
    private Double rating;
    @Column(name = "mov_image")
    private String image;

    // ---------------------------------
    // Relations
    // ---------------------------------
    @ManyToMany
    @JoinTable(
            name = "movie_genre",
            joinColumns = @JoinColumn(name = "mov_id"),
            inverseJoinColumns = @JoinColumn(name = "gen_id")
    )
    private List<Genre> relatedGenres;

    // ----------------------
    // To String
    //
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("title", title);
        json.put("description", description);
        json.put("duration", duration);
        json.put("year", year);
        json.put("rating", rating);
        json.put("image", image);
        return json.toString();
    }
}
