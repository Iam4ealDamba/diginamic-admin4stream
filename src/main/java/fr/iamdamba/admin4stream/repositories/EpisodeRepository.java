package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.Episode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EpisodeRepository extends JpaRepository<Episode, Long> {
    public Episode findByTitle(String title);
}
