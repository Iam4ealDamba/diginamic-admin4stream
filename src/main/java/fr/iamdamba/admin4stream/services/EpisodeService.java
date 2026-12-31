package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.episodes.EpisodeCreateDTO;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeOneDTO;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeUpdateDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieSearchDto;
import fr.iamdamba.admin4stream.entities.EpisodeEntity;
import fr.iamdamba.admin4stream.entities.SeasonEntity;
import fr.iamdamba.admin4stream.repositories.EpisodeRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EpisodeService implements ServiceInterface<EpisodeOneDTO, EpisodeCreateDTO, EpisodeUpdateDTO, Long> {
    @Autowired
    private EpisodeRepository episodeRepository;
    protected final Log logger = LogFactory.getLog(this.getClass());

    /**
     * Save a new episode
     *
     * @param newEntity
     * @return
     */
    @Override
    public EpisodeOneDTO save(EpisodeCreateDTO newEntity) {
        if (episodeRepository.existsByTitle(newEntity.getTitle())) {
            return null;
        } else {
            EpisodeEntity episodeEntity = new EpisodeEntity();
            episodeEntity.setTitle(newEntity.getTitle());
            episodeEntity.setDescription(newEntity.getDescription());
            episodeEntity.setNumber(newEntity.getNumber());
            episodeEntity.setDuration(newEntity.getDuration());
            episodeEntity.setYear(newEntity.getYear());
            episodeEntity.setRating(newEntity.getRating());
            episodeEntity.setImage(newEntity.getImage());

            if (newEntity.getSeason() != null) {
                SeasonEntity seasonEntity = SeasonEntity.builder().id(newEntity.getSeason().getId())
                        .title(newEntity.getSeason().getTitle()).number(newEntity.getSeason().getNumber())
                        .description(newEntity.getSeason().getDescription()).build();
                episodeEntity.setSeasonEntity(seasonEntity);
            }

            EpisodeEntity savedEpisode = episodeRepository.save(episodeEntity);
            EpisodeOneDTO episodeOneDTO = EpisodeOneDTO.build(savedEpisode);

            return EpisodeOneDTO.build(episodeEntity);
        }
    }

    /**
     * Find all episodes
     *
     * @return
     */
    @Override
    public List<EpisodeOneDTO> findAll() {
        return episodeRepository.findAll().stream().map(EpisodeOneDTO::build).toList();
    }

    /**
     * Find an episode by id
     *
     * @param id
     * @return
     */
    @Override
    public EpisodeOneDTO findById(Long id) {
        Optional<EpisodeEntity> episode = episodeRepository.findById(id);

        if (episode.isPresent()) {
            return EpisodeOneDTO.build(episode.get());
        } else {
            return null;
        }
    }

    /**
     * Update an episode
     *
     * @param id
     * @param newEntity
     * @return
     */
    @Override
    public EpisodeOneDTO update(Long id, EpisodeUpdateDTO newEntity) {
        Optional<EpisodeEntity> episode = episodeRepository.findById(id);

        if (episode.isPresent()) {
            EpisodeEntity episodeEntity = episode.get();
            episodeEntity.setTitle(newEntity.getTitle());
            episodeEntity.setDescription(newEntity.getDescription());
            episodeEntity.setDuration(newEntity.getDuration());
            episodeEntity.setYear(newEntity.getYear());
            episodeEntity.setRating(newEntity.getRating());
            episodeEntity.setImage(newEntity.getImage());

            EpisodeEntity updatedEpisode = episodeRepository.save(episodeEntity);
            EpisodeOneDTO episodeOneDTO = EpisodeOneDTO.build(updatedEpisode);

            return EpisodeOneDTO.build(episodeEntity);
        } else {
            return null;
        }
    }

    /**
     * Delete an episode
     *
     * @param id
     * @return
     */
    @Override
    public EpisodeOneDTO delete(Long id) {
        Optional<EpisodeEntity> episode = episodeRepository.findById(id);

        if (episode.isPresent()) {
            episodeRepository.delete(episode.get());

            return EpisodeOneDTO.build(episode.get());
        } else {
            return null;
        }
    }
}
