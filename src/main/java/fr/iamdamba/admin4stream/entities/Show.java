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
@Table(name = "tv_shows")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "show_title", nullable = false, unique = true)
    private String title;
    @Column(name = "show_description")
    private String description;
    @Column(name = "show_duration")
    private Integer duration;
    @Column(name = "show_year")
    private Integer year;
    @Column(name = "show_rating")
    private Double rating;
    @Column(name = "show_image")
    private String image;

    // ----------------------
    // Relations
    // ----------------------
    @ManyToMany
    @JoinTable(
            name = "show_genre",
            joinColumns = @JoinColumn(name = "show_id"),
            inverseJoinColumns = @JoinColumn(name = "gen_id")
    )
    private List<Genre> relatedGenres;

    @OneToMany(mappedBy = "show")
    private List<Episode> episodesList;

    // ----------------------
    // To String
    // ----------------------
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
