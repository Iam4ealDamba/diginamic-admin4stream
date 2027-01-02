package fr.iamdamba.admin4stream.repositories;

import fr.iamdamba.admin4stream.dtos.movies.projection.MovieSearchProjection;
import fr.iamdamba.admin4stream.entities.MovieEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<MovieEntity, Long> {
    public MovieEntity findByTitle(String title);

    public Boolean existsByTitle(String title);

    // Compter tous les films ajoutés après une certaine date
    @Query("SELECT COUNT(m) FROM MovieEntity m WHERE m.createdAt >= :date")
    long countMoviesAddedAfter(LocalDateTime date);

    @Query(value = """
             SELECT 
                 m.id,
                 m.mov_title as title,
                 ts_rank(
                     m.search_vector,
                     websearch_to_tsquery('simple', :query)
                 ) AS fts_score,
                 similarity(
                     m.mov_title,
                     :query
                 ) AS trgm_score
             FROM movies AS m
            WHERE
                 (:query is null or :query = ``)
                 or (
                     m.search_vector @@ websearch_to_tsquery('simple', :query) or
                     m.mov_title % :query
                 )
             order by fts_score desc, trgm_score desc
             limit 10;
            """, countQuery = """
                select count(*)
                from movies as m
                WHERE
                (:query is null or :query = ``)
                or (
                    m.search_vector @@ websearch_to_tsquery('simple', :query) or
                    m.mov_title % :query
                )
            """,
            nativeQuery = true)
    Page<MovieSearchProjection> searchBySimilarity(String query, Pageable pageable);
}
