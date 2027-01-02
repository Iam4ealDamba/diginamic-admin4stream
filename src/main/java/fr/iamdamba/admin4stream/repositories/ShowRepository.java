package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.dtos.movies.projection.MovieSearchProjection;
import fr.iamdamba.admin4stream.dtos.shows.projection.ShowSearchProjection;
import fr.iamdamba.admin4stream.entities.ShowEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<ShowEntity, Long> {
    public ShowEntity findByTitle(String title);

    public boolean existsByTitle(String title);

    @Query("SELECT COUNT(s) FROM ShowEntity s WHERE s.createdAt >= :date")
    long countShowsAddedAfter(LocalDateTime date);

    @Query(value = """
            SELECT 
                s.id,
                s.show_title as title,
                ts_rank(
                    s.search_vector,
                    websearch_to_tsquery('simple', :query)
                ) AS fts_score,
                similarity(
                    s.show_title,
                    :query
                ) AS trgm_score
            FROM tv_shows AS s
            WHERE
                (:query is null or :query = '')
                or (
                    s.search_vector @@ websearch_to_tsquery('simple', :query) or
                    s.show_title % :query
                )
            order by fts_score desc, trgm_score desc;
            """,
            countQuery = """
                select count(*)
                from tv_shows as s
                WHERE
                (:query is null or :query = '')
                or (
                    s.search_vector @@ websearch_to_tsquery('simple', :query) or
                    s.show_title % :query
                )
            """,
            nativeQuery = true)
    Page<ShowSearchProjection> searchBySimilarity(String query, Pageable pageable);
}
