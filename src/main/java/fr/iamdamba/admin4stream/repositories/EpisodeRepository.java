package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.EpisodeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EpisodeRepository extends JpaRepository<EpisodeEntity, Long> {
    public EpisodeEntity findByTitle(String title);

    public Boolean existsByTitle(String title);

    Integer countBySeasonEntity_Id(Long seasonEntityId);
}
