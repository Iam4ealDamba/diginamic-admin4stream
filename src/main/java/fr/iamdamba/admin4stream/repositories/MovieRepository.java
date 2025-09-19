package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface MovieRepository extends JpaRepository<MovieEntity, Long> {
    public MovieEntity findByTitle(String title);

    public Boolean existsByTitle(String title);

    // Compter tous les films ajoutés après une certaine date
    @Query("SELECT COUNT(m) FROM MovieEntity m WHERE m.createdAt >= :date")
    long countMoviesAddedAfter(LocalDateTime date);
}
