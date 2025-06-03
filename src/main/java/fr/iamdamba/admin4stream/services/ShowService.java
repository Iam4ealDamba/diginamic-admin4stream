package fr.iamdamba.admin4stream.services;

import com.meilisearch.sdk.model.SearchResult;
import fr.iamdamba.admin4stream.dtos.movies.MovieSearchDto;
import fr.iamdamba.admin4stream.dtos.shows.ShowCreateDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowOneDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowSearchDto;
import fr.iamdamba.admin4stream.dtos.shows.ShowUpdateDTO;
import fr.iamdamba.admin4stream.entities.ShowEntity;
import fr.iamdamba.admin4stream.repositories.ShowRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShowService implements ServiceInterface<ShowOneDTO, ShowCreateDTO, ShowUpdateDTO, Long> {
    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private MeiliSearchService meiliSearchService;

    protected final Log logger = LogFactory.getLog(this.getClass());

    /**
     * Search shows in Meilisearch
     *
     * @param searchDto
     * @return
     */
    public JSONObject search(ShowSearchDto searchDto) {
        SearchResult searchResult = null;
        try {
            searchResult = meiliSearchService.searchDocument("shows", searchDto.getQuery(), searchDto.getGenreToFilter(), searchDto.getLimit(), searchDto.getOffset());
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
     * Create a new show in the database and Meilisearch
     *
     * @param newEntity
     * @return
     */
    @Override
    public ShowOneDTO save(ShowCreateDTO newEntity) {
        if (showRepository.existsByTitle(newEntity.getTitle())) {
            return null;
        } else {
            ShowEntity showEntity = new ShowEntity();
            showEntity.setTitle(newEntity.getTitle());
            showEntity.setDescription(newEntity.getDescription());
            showEntity.setDuration(newEntity.getDuration());
            showEntity.setYear(newEntity.getYear());
            showEntity.setRating(newEntity.getRating());
            showEntity.setImage(newEntity.getImage());

            if (newEntity.getRelatedGenres() != null) {
                showEntity.setRelatedGenreEntities(newEntity.getRelatedGenres());
            }

            showRepository.save(showEntity);

            try {
                // Create a new index in MeiliSearch
                meiliSearchService.addDocument("shows", ShowOneDTO.builder()
                        .id(showEntity.getId())
                        .title(showEntity.getTitle())
                        .description(showEntity.getDescription())
                        .duration(showEntity.getDuration())
                        .year(showEntity.getYear())
                        .rating(showEntity.getRating())
                        .image(showEntity.getImage())
                        .relatedGenres(showEntity.getRelatedGenreEntities().stream().map(genre -> genre.getName()).toList())
                        .build().toString());
            } catch (Exception e) {
                logger.error("Error while adding document to MeiliSearch");
                throw new RuntimeException(e);
            }

            return ShowOneDTO.build(showEntity);
        }
    }

    /**
     * Find all shows
     *
     * @return
     */
    @Override
    public List<ShowOneDTO> findAll() {
        return showRepository.findAll().stream().map(ShowOneDTO::build).toList();
    }

    /**
     * Find a show by id
     *
     * @param id
     * @return
     */
    @Override
    public ShowOneDTO findById(Long id) {
        Optional<ShowEntity> show = showRepository.findById(id);
        if (show.isPresent()) {
            return ShowOneDTO.build(show.get());
        } else {
            return null;
        }
    }

    /**
     * Update a show in the database and Meilisearch
     *
     * @param id
     * @param newEntity
     * @return
     */
    @Override
    public ShowOneDTO update(Long id, ShowUpdateDTO newEntity) {
        Optional<ShowEntity> show = showRepository.findById(id);
        if (show.isPresent()) {
            ShowEntity showEntity = show.get();
            showEntity.setTitle(newEntity.getTitle());
            showEntity.setDescription(newEntity.getDescription());
            showEntity.setDuration(newEntity.getDuration());
            showEntity.setYear(newEntity.getYear());
            showEntity.setRating(newEntity.getRating());
            showEntity.setImage(newEntity.getImage());
            showRepository.save(showEntity);

            try {
                // Update the document in MeiliSearch
                meiliSearchService.updateDocument("shows", String.valueOf(id), ShowOneDTO.builder()
                        .id(showEntity.getId())
                        .title(showEntity.getTitle())
                        .description(showEntity.getDescription())
                        .duration(showEntity.getDuration())
                        .year(showEntity.getYear())
                        .rating(showEntity.getRating())
                        .image(showEntity.getImage())
                        .relatedGenres(showEntity.getRelatedGenreEntities().stream().map(genre -> genre.getName()).toList())
                        .build().toString());
            } catch (Exception e) {
                logger.error("Error while updating document in MeiliSearch");
                throw new RuntimeException(e);
            }

            return ShowOneDTO.build(showEntity);
        } else {
            return null;
        }
    }

    /**
     * Delete a show from the database and Meilisearch
     *
     * @param id
     * @return
     */
    @Override
    public ShowOneDTO delete(Long id) {
        Optional<ShowEntity> show = showRepository.findById(id);
        if (show.isPresent()) {
            showRepository.delete(show.get());
            try {
                meiliSearchService.deleteDocument("shows", String.valueOf(id));
            } catch (Exception e) {
                logger.error("Error while deleting document from MeiliSearch");
                throw new RuntimeException(e);
            }
            return ShowOneDTO.build(show.get());
        } else {
            return null;
        }
    }
}
