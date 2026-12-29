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
@Table(name = "tv_shows")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ShowEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "show_title", nullable = false)
    private String title;
    @Column(name = "show_description", columnDefinition = "TEXT")
    private String description;
    @Column(name = "show_duration")
    private Integer duration;
    @Column(name = "show_year")
    private Integer year;
    @Column(name = "show_rating")
    private Double rating;
    @Column(name = "show_image")
    private String image;
    @Column(name = "show_status")
    private String status;
    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private LocalDateTime createdAt;

    // ----------------------
    // Relations
    // ----------------------
    @ManyToMany
    @JoinTable(
            name = "show_genre",
            joinColumns = @JoinColumn(name = "show_id"),
            inverseJoinColumns = @JoinColumn(name = "gen_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"show_id", "gen_id"})
    )
    private List<GenreEntity> relatedGenreEntities;

    @OneToMany(mappedBy = "showEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SeasonEntity> seasonEntities;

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

    public Object getT() {
        return null;
    }
}
