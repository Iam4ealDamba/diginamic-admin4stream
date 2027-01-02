package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.SeasonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeasonRepository extends JpaRepository<SeasonEntity, Long> {
    public SeasonEntity findByTitle(String title);

    public Boolean existsByTitle(String title);

    Integer countByShowEntity_Id(Long showEntityId);

    List<SeasonEntity> findAllByShowEntity_Id(Long showEntityId);
}
