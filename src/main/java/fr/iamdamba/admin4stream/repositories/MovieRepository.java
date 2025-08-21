package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<MovieEntity, Long> {
    public MovieEntity findByTitle(String title);

    public Boolean existsByTitle(String title);
}
