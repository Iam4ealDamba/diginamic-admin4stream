package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, Long> {
    public MemberEntity findByEmail(String email);
    public Optional<MemberEntity> findByUsername(String username);
    public Boolean existsByUsername(String username);
}