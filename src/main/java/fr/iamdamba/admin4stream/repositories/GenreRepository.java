package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.GenreEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GenreRepository extends JpaRepository<GenreEntity, Long> {
    public GenreEntity findByName(String name);

}
