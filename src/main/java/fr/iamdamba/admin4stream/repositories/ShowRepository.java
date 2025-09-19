package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.ShowEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface ShowRepository extends JpaRepository<ShowEntity, Long> {
    public ShowEntity findByTitle(String title);

    public boolean existsByTitle(String title);

    @Query("SELECT COUNT(s) FROM ShowEntity s WHERE s.createdAt >= :date")
    long countShowsAddedAfter(LocalDateTime date);
}
