package fr.iamdamba.admin4stream.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

/**
 * Represented an episode of a tv show
 */
@Entity
@Table(name = "episodes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Episode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "ep_title", nullable = false, unique = true)
    private String title;
    @Column(name = "ep_description")
    private String description;
    @Column(name = "ep_duration")
    private Integer duration;
    @Column(name = "ep_year")
    private Integer year;
    @Column(name = "ep_rating")
    private Double rating;
    @Column(name = "ep_image")
    private String image;

    // ----------------------
    // Relations
    // ----------------------
    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;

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
