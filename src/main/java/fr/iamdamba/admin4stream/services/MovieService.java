package fr.iamdamba.admin4stream.services;

import com.meilisearch.sdk.model.SearchResult;
import fr.iamdamba.admin4stream.dtos.genres.GenreOneDTO;
import fr.iamdamba.admin4stream.dtos.movies.*;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.entities.MovieEntity;
import fr.iamdamba.admin4stream.repositories.MovieRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MovieService implements ServiceInterface<MovieOneDTO, MovieCreateDTO, MovieUpdateDTO, Long> {
    @Autowired
    private MovieRepository movieRepository;

    // @Autowired
    // private MeiliSearchService meiliSearchService;

    protected final Log logger = LogFactory.getLog(this.getClass());

    /**
     * Search movies in Meilisearch
     *
     * @param searchDto
     * @return
     */
    public JSONObject search(MovieSearchDto searchDto) {
        SearchResult searchResult = null;
        try {
            // searchResult = meiliSearchService.searchDocument("movies", searchDto.getQuery(), searchDto.getGenreToFilter(), searchDto.getLimit(), searchDto.getOffset());
        } catch (Exception e) {
            logger.error("Error while searching in MeiliSearch: " + e.getMessage());
            return null;
        }
        if (searchResult == null) {
            return null;
        }

        JSONObject result = new JSONObject();
        result.put("hits", searchResult.getHits());
        result.put("query", searchDto.getQuery());
        result.put("genreToFilter", searchDto.getGenreToFilter());
        result.put("timeTookInMs", searchResult.getProcessingTimeMs());
        result.put("limit", searchDto.getLimit());
        result.put("offset", searchDto.getOffset());
        result.put("total", searchResult.getEstimatedTotalHits());
        return result;
    }

    /**
     * Add a movie to the database and Meilisearch
     *
     * @param newEntity
     * @return
     */
    @Override
    public MovieOneDTO save(MovieCreateDTO newEntity) {
        if (movieRepository.existsByTitle(newEntity.getTitle())) {
            return null;
        } else {
            MovieEntity movieEntity = new MovieEntity();
            movieEntity.setTitle(newEntity.getTitle());
            movieEntity.setDescription(newEntity.getDescription());
            movieEntity.setDuration(newEntity.getDuration());
            movieEntity.setYear(newEntity.getYear());
            movieEntity.setRating(newEntity.getRating());
            movieEntity.setImage(newEntity.getImage());

            if (newEntity.getRelatedGenres() != null) {
                movieEntity.setRelatedGenreEntities(newEntity.getRelatedGenres());
            }

            movieRepository.save(movieEntity);

            try {
                // meiliSearchService.addDocument("movies", MovieOneDTO.build(movieEntity).toString());
            } catch (Exception e) {
                logger.error("Error while adding document to MeiliSearch: " + e.getMessage());
            }

            return MovieOneDTO.build(movieEntity);
        }
    }

    /**
     * Find all movies
     *
     * @return
     */
    @Override
    public List<MovieOneDTO> findAll() {
        return movieRepository.findAll().stream()
                .map(MovieOneDTO::build)
                .toList();
    }

    /**
     * Find a movie by id
     *
     * @param id
     * @return
     */
    @Override
    public MovieOneDTO findById(Long id) {
        Optional<MovieEntity> movie = movieRepository.findById(id);
        if (movie.isPresent()) {
            return MovieOneDTO.build(movie.get());
        } else {
            return null;
        }
    }

    /**
     * Update a movie in the database and Meilisearch
     *
     * @param id
     * @param newEntity
     * @return
     */
    @Override
    public MovieOneDTO update(Long id, MovieUpdateDTO newEntity) {
        Optional<MovieEntity> movie = movieRepository.findById(id);
        if (movie.isPresent()) {
            MovieEntity movieEntity = movie.get();
            movieEntity.setTitle(newEntity.getTitle());
            movieEntity.setDescription(newEntity.getDescription());
            movieEntity.setDuration(newEntity.getDuration());
            movieEntity.setYear(newEntity.getYear());
            movieEntity.setRating(newEntity.getRating());
            movieEntity.setImage(newEntity.getImage());

            if (newEntity.getRelatedGenres() != null) {
                movieEntity.setRelatedGenreEntities(
                        newEntity.getRelatedGenres().stream()
                                .map(e -> GenreEntity.builder().id(e.getId()).name(e.getName()).build())
                                .collect(Collectors.toList())
                );
            }

            MovieEntity updatedMovie = movieRepository.save(movieEntity);
            MovieOneDTO movieDTO = MovieOneDTO.build(updatedMovie);

            try {
                // meiliSearchService.updateDocument("movies", movieDTO.toString());
            } catch (Exception e) {
                logger.error("Error while updating document in MeiliSearch: " + e.getMessage());
            }

            return movieDTO;
        } else {
            return null;
        }
    }

    /**
     * Delete a movie from the database and Meilisearch
     *
     * @param id
     * @return
     */
    @Override
    public MovieOneDTO delete(Long id) {
        Optional<MovieEntity> movie = movieRepository.findById(id);
        if (movie.isPresent()) {
            MovieEntity movieEntity = movie.get();
            if (movieEntity.getRelatedGenreEntities() != null) {
                movieEntity.getRelatedGenreEntities().clear();
            }
            movieRepository.saveAndFlush(movieEntity);
            movieRepository.delete(movieEntity);
            try {
                // meiliSearchService.deleteDocument("movies", String.valueOf(id));
            } catch (Exception e) {
                logger.error("Error while deleting document from MeiliSearch: " + e.getMessage());
            }
            return MovieOneDTO.build(movieEntity);
        } else {
            return null;
        }
    }
}

