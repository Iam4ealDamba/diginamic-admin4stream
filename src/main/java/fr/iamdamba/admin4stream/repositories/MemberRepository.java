package fr.iamdamba.admin4stream.repositories;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import fr.iamdamba.admin4stream.entities.MemberEntity;

@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, Long> {
	public MemberEntity findByEmail(String email);

	public Optional<MemberEntity> findByUsername(String username);

	public Boolean existsByUsername(String username);

	public Boolean existsByEmail(String email);

	@Query("SELECT COUNT(m) FROM MemberEntity m WHERE m.createdAt >= :date")
	long countMembersAddedAfter(LocalDateTime date);
}