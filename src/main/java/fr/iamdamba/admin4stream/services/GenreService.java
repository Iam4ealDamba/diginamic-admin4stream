package fr.iamdamba.admin4stream.services;

import com.meilisearch.sdk.model.SearchResult;
import fr.iamdamba.admin4stream.dtos.genres.GenreCreateDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreOneDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreSearchDto;
import fr.iamdamba.admin4stream.dtos.genres.GenreUpdateDTO;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.repositories.GenreRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class GenreService implements ServiceInterface<GenreOneDTO, GenreCreateDTO, GenreUpdateDTO, Long> {
    @Autowired
    GenreRepository genreRepository;
    @Autowired
    MeiliSearchService meiliSearchService;

    protected final Log logger = LogFactory.getLog(this.getClass());

    public List<GenreOneDTO> search(GenreSearchDto search) {
        SearchResult searchResult = null;
        try {
            searchResult = meiliSearchService.searchDocument("genres", search.getQuery(), "", search.getLimit(), search.getOffset());
        } catch (Exception e) {
            logger.error("Error while searching in MeiliSearch: " + e.getMessage());
            return new ArrayList<>();
        }
        if (searchResult == null) {
            return new ArrayList<>();
        }

        return searchResult.getHits().stream().map(GenreOneDTO::build).toList();
    }

    /**
     * @param newEntity
     * @return
     */
    @Override
    public GenreOneDTO save(GenreCreateDTO newEntity) {
        Optional<GenreEntity> genre = genreRepository.findAll().stream().filter(g -> g.getName().equals(newEntity.getName())).findAny();

        if (genre.isPresent()) {
            return null;
        } else {
            GenreEntity genreEntity = new GenreEntity();
            genreEntity.setName(newEntity.getName());

            GenreEntity saved = genreRepository.save(genreEntity);
            GenreOneDTO dto = GenreOneDTO.build(saved);

            try {
                meiliSearchService.addDocument("genres", dto.toString());
            } catch (Exception e) {
                logger.error("Error while searching in MeiliSearch: " + e.getMessage());
            }

            return GenreOneDTO.build(genreEntity);
        }
    }

    /**
     * @return
     */
    @Override
    public List<GenreOneDTO> findAll() {
        return genreRepository.findAll().stream().map(GenreOneDTO::build).toList();
    }

    /**
     * @param id
     * @return
     */
    @Override
    public GenreOneDTO findById(Long id) {
        Optional<GenreEntity> genre = genreRepository.findById(id);
        if (genre.isPresent()) {
            return GenreOneDTO.build(genre.get());
        } else {
            return null;
        }
    }

    /**
     * @param id
     * @param newEntity
     * @return
     */
    @Override
    public GenreOneDTO update(Long id, GenreUpdateDTO newEntity) {
        Optional<GenreEntity> genre = genreRepository.findById(id);
        if (genre.isPresent()) {
            GenreEntity genreEntity = genre.get();
            genreEntity.setName(newEntity.getName());
            genreRepository.save(genreEntity);
            return GenreOneDTO.build(genreEntity);
        } else {
            return null;
        }
    }

    /**
     * @param id
     * @return
     */
    @Override
    public GenreOneDTO delete(Long id) {
        Optional<GenreEntity> genre = genreRepository.findById(id);
        if (genre.isPresent()) {
            genreRepository.delete(genre.get());
            return GenreOneDTO.build(genre.get());
        } else {
            return null;
        }
    }
}
