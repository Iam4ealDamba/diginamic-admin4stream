package fr.iamdamba.admin4stream.services;

import com.meilisearch.sdk.model.SearchResult;
import fr.iamdamba.admin4stream.dtos.movies.MovieSearchDto;
import fr.iamdamba.admin4stream.dtos.shows.ShowCreateDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowOneDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowSearchDto;
import fr.iamdamba.admin4stream.dtos.shows.ShowUpdateDTO;
import fr.iamdamba.admin4stream.dtos.shows.projection.ShowSearchProjection;
import fr.iamdamba.admin4stream.entities.GenreEntity;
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
import java.util.stream.Collectors;

@Service
public class ShowService implements ServiceInterface<ShowOneDTO, ShowCreateDTO, ShowUpdateDTO, Long> {
    @Autowired
    private ShowRepository showRepository;

    // @Autowired
    // private MeiliSearchService meiliSearchService;

    protected final Log logger = LogFactory.getLog(this.getClass());

    /**
     * Search shows in Meilisearch
     *
     * @param searchDto
     * @return
     */
    public List<ShowSearchProjection> search(ShowSearchDto searchDto) {
        return showRepository.searchBySimilarity(searchDto.getQuery());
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
                showEntity.setRelatedGenreEntities(
                        newEntity.getRelatedGenres().stream()
                                .map(e -> GenreEntity.builder().id(e.getId()).name(e.getName()).build())
                                .collect(Collectors.toList()));
            }

            ShowEntity savedShow = showRepository.save(showEntity);
            ShowOneDTO showDTO = ShowOneDTO.build(savedShow);

            try {
                // meiliSearchService.addDocument("shows", showDTO.toString());
            } catch (Exception e) {
                logger.error("Error while adding document to MeiliSearch: " + e.getMessage());
            }

            return showDTO;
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

            if (newEntity.getRelatedGenres() != null) {
                showEntity.setRelatedGenreEntities(
                        newEntity.getRelatedGenres().stream()
                                .map(e -> GenreEntity.builder().id(e.getId()).name(e.getName()).build())
                                .collect(Collectors.toList()));
            }
            ShowEntity updatedShow = showRepository.save(showEntity);
            ShowOneDTO showDTO = ShowOneDTO.build(updatedShow);

            try {
                // meiliSearchService.updateDocument("shows", showDTO.toString());
            } catch (Exception e) {
                logger.error("Error while updating document in MeiliSearch: " + e.getMessage());
            }

            return showDTO;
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
                // meiliSearchService.deleteDocument("shows", String.valueOf(id));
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
