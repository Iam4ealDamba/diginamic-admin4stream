package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.episodes.EpisodeCreateDTO;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeOneDTO;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeUpdateDTO;
import fr.iamdamba.admin4stream.entities.Episode;
import fr.iamdamba.admin4stream.repositories.EpisodeRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EpisodeService implements ServiceInterface<EpisodeOneDTO, EpisodeCreateDTO, EpisodeUpdateDTO, Long> {
    @Autowired
    private EpisodeRepository episodeRepository;

    @Override
    public EpisodeOneDTO save(EpisodeCreateDTO newEntity) {
        Optional<Episode> episode = episodeRepository.findAll().stream().filter(ep -> ep.getTitle().equals(newEntity.getTitle())).findAny();

        if (episode.isPresent()) {
            return null;
        } else {
            Episode episodeEntity = new Episode();
            episodeEntity.setTitle(newEntity.getTitle());
            episodeEntity.setDescription(newEntity.getDescription());
            episodeEntity.setDuration(newEntity.getDuration());
            episodeEntity.setYear(newEntity.getYear());
            episodeEntity.setRating(newEntity.getRating());
            episodeEntity.setImage(newEntity.getImage());
            episodeRepository.save(episodeEntity);

            return EpisodeOneDTO.build(episodeEntity);
        }
    }

    @Override
    public List<EpisodeOneDTO> findAll() {
        return episodeRepository.findAll().stream().map(EpisodeOneDTO::build).toList();
    }

    @Override
    public EpisodeOneDTO findById(Long id) {
        Optional<Episode> episode = episodeRepository.findById(id);

        if (episode.isPresent()) {
            return EpisodeOneDTO.build(episode.get());
        } else {
            return null;
        }
    }

    @Override
    public EpisodeOneDTO update(Long id, EpisodeUpdateDTO newEntity) {
        Optional<Episode> episode = episodeRepository.findById(id);

        if (episode.isPresent()) {
            Episode episodeEntity = episode.get();
            episodeEntity.setTitle(newEntity.getTitle());
            episodeEntity.setDescription(newEntity.getDescription());
            episodeEntity.setDuration(newEntity.getDuration());
            episodeEntity.setYear(newEntity.getYear());
            episodeEntity.setRating(newEntity.getRating());
            episodeEntity.setImage(newEntity.getImage());
            episodeRepository.save(episodeEntity);

            return EpisodeOneDTO.build(episodeEntity);
        } else {
            return null;
        }
    }

    @Override
    public EpisodeOneDTO delete(Long id) {
        Optional<Episode> episode = episodeRepository.findById(id);

        if (episode.isPresent()) {
            episodeRepository.delete(episode.get());
            return EpisodeOneDTO.build(episode.get());
        } else {
            return null;
        }
    }
}
