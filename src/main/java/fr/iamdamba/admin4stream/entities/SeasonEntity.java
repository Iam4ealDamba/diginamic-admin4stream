package fr.iamdamba.admin4stream.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.json.JSONObject;

import java.util.List;

@Entity
@Table(name = "seasons")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SeasonEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "season_number", nullable = false)
    private Integer number;
    @Column(name = "season_title")
    private String title;
    @Column(name = "season_description", columnDefinition = "TEXT")
    private String description;

    // ----------------------
    // Relationships
    // ----------------------
    @ManyToOne
    @JoinColumn(name = "show_id")
    private ShowEntity showEntity;

    @OneToMany(mappedBy = "seasonEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EpisodeEntity> episodesList;

    // ----------------------
    // To String
    // ----------------------
    @Override
    public String toString() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("number", number);
        json.put("title", title);
        json.put("description", description);
        return json.toString();
    }
}
