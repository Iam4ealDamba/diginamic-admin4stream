package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
    public Show findByTitle(String title);
}
