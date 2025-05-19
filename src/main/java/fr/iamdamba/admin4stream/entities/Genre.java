package fr.iamdamba.admin4stream.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

import java.util.List;

/**
 * Represented the genre of a video
 */
@Entity
@Table(name = "genres")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Genre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "genre_name", nullable = false, unique = true)
    private String name;

    // ----------------------
    // Relations
    // ----------------------

    @ManyToMany(mappedBy = "relatedGenres")
    private List<Movie> movies;

    @ManyToMany(mappedBy = "relatedGenres")
    private List<Show> tvShows;

    // ----------------------
    // To String
    // ----------------------

    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("name", name);
        return json.toString();
    }
}
