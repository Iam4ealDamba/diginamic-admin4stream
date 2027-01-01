package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.GenreEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GenreRepository extends JpaRepository<GenreEntity, Long> {
    GenreEntity findByName(String name);

    Page<GenreEntity> searchByName(String name, Pageable pageable);
}
