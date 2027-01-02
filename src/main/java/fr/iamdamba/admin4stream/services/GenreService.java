package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.genres.GenreCreateDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreOneDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreSearchDto;
import fr.iamdamba.admin4stream.dtos.genres.GenreUpdateDTO;
import fr.iamdamba.admin4stream.entities.GenreEntity;
import fr.iamdamba.admin4stream.repositories.GenreRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class GenreService implements ServiceInterface<GenreOneDTO, GenreCreateDTO, GenreUpdateDTO, Long> {
    @Autowired
    GenreRepository genreRepository;

    protected final Log logger = LogFactory.getLog(this.getClass());

    public Page<GenreOneDTO> search(String search, Pageable pageable) {
        search = search == null ? "" : search.trim();
        Page<GenreEntity> resultPage = genreRepository.searchByName(search, pageable);
        Page<GenreOneDTO> result = resultPage.map(GenreOneDTO::build);

        return result;
    }

    /**
     * @param newEntity
     * @return
     */
    @Override
    public GenreOneDTO save(GenreCreateDTO newEntity) {
        Optional<GenreEntity> genre = genreRepository.findAll().stream()
                .filter(g -> g.getName().equals(newEntity.getName())).findAny();

        if (genre.isPresent()) {
            return null;
        } else {
            GenreEntity genreEntity = new GenreEntity();
            genreEntity.setName(newEntity.getName());

            GenreEntity saved = genreRepository.save(genreEntity);
            GenreOneDTO dto = GenreOneDTO.build(saved);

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

            GenreEntity saved = genreRepository.save(genreEntity);
            GenreOneDTO dto = GenreOneDTO.build(saved);

            return dto;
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
