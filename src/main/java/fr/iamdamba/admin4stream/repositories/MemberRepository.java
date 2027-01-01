package fr.iamdamba.admin4stream.repositories;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    @Query(value = """
            select m.*
            from members as m
            where
                :search is not null
                and trim(:search) <> ''
                and(
                    lower(m.mem_username) ilike lower(concat('%', :search, '%')) or 	
                    lower(m.mem_first_name) ilike lower(concat('%', :search, '%')) or	
                    lower(m.mem_last_name) ilike lower(concat('%', :search, '%'))     
                )
            """, countQuery = """
            SELECT COUNT(*)
            FROM members m
            where
                :search is not null
                and trim(:search) <> ''
                and(
                    lower(m.mem_username) ilike lower(concat('%', :search, '%')) or 	
                    lower(m.mem_first_name) ilike lower(concat('%', :search, '%')) or	
                    lower(m.mem_last_name) ilike lower(concat('%', :search, '%'))     
                )
            """, nativeQuery = true)
    Page<MemberEntity> searchMember(@Param("search") String search, Pageable pageable);
}