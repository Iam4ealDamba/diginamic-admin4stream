package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.SubscriberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriberRepository extends JpaRepository<SubscriberEntity, Long> {
    public Optional<SubscriberEntity> findByUsername(String email);

    public Boolean existsByUsername(String email);
}
