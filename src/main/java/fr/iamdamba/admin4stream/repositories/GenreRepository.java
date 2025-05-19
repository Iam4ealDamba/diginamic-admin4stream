package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {
    public Genre findByName(String name);

}
