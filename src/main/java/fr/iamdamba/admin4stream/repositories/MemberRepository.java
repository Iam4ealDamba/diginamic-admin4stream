package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.entities.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    public Member findByEmail(String email);
    public Member findByUsername(String username);
}