package fr.iamdamba.admin4stream.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.json.JSONObject;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Represented a movie object
 */
@Entity
@Table(name = "movies")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MovieEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "mov_title", nullable = false, unique = true)
    private String title;
    @Column(name = "mov_description", columnDefinition = "TEXT")
    private String description;
    @Column(name = "mov_duration")
    private Integer duration;
    @Column(name = "mov_year")
    private Integer year;
    @Column(name = "mov_rating")
    private Double rating;
    @Column(name = "mov_image")
    private String image;
    @Column(name = "mov_status")
    private String status;
    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private LocalDateTime createdAt;

    // ---------------------------------
    // Relations
    // ---------------------------------
    @ManyToMany
    @JoinTable(
            name = "movie_genre",
            joinColumns = @JoinColumn(name = "mov_id"),
            inverseJoinColumns = @JoinColumn(name = "gen_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"mov_id", "gen_id"})
    )
    private List<GenreEntity> relatedGenreEntities;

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
