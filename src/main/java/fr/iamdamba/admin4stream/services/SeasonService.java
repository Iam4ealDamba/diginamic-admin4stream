package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.seasons.SeasonCreateDto;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonOneDto;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonUpdateDto;
import fr.iamdamba.admin4stream.entities.EpisodeEntity;
import fr.iamdamba.admin4stream.entities.SeasonEntity;
import fr.iamdamba.admin4stream.entities.ShowEntity;
import fr.iamdamba.admin4stream.repositories.SeasonRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeasonService implements ServiceInterface<SeasonOneDto, SeasonCreateDto, SeasonUpdateDto, Long> {
    @Autowired
    private SeasonRepository seasonRepository;
    // @Autowired
    // private MeiliSearchService meiliSearchService;

    protected final Log logger = LogFactory.getLog(this.getClass());

    @Override
    public SeasonOneDto save(SeasonCreateDto newEntity) {
        SeasonEntity seasonEntity = new SeasonEntity();
        ShowEntity showEntity = ShowEntity.builder().id(newEntity.getShow().getId()).title(newEntity.getShow().getTitle()).year(newEntity.getShow().getYear())
                .description(newEntity.getShow().getDescription()).rating(newEntity.getShow().getRating()).image(newEntity.getShow().getImage()).build();

        seasonEntity.setNumber(newEntity.getNumber());
        seasonEntity.setTitle(newEntity.getTitle());
        seasonEntity.setDescription(newEntity.getDescription());
        seasonEntity.setShowEntity(showEntity);
        seasonEntity.setEpisodesList(new ArrayList<>());

        SeasonEntity savedSeason = seasonRepository.save(seasonEntity);
        SeasonOneDto seasonOneDto = SeasonOneDto.build(savedSeason);

        try {
            // meiliSearchService.addDocument("seasons", seasonOneDto.toString());
        } catch (Exception e) {
            logger.error("Error while adding document to MeiliSearch: " + e.getMessage());
        }

        return SeasonOneDto.build(seasonEntity);
    }

    @Override
    public List<SeasonOneDto> findAll() {
        return seasonRepository.findAll().stream().map(SeasonOneDto::build).toList();
    }

    @Override
    public SeasonOneDto findById(Long id) {
        if (seasonRepository.findById(id).isEmpty()) {
            return null;
        } else {
            return SeasonOneDto.build(seasonRepository.findById(id).get());
        }
    }

    @Override
    public SeasonOneDto update(Long id, SeasonUpdateDto newEntity) {
        if (seasonRepository.findById(id).isEmpty()) {
            return null;
        } else {
            SeasonEntity seasonEntity = seasonRepository.findById(id).get();
            seasonEntity.setNumber(newEntity.getNumber());
            seasonEntity.setTitle(newEntity.getTitle());
            seasonEntity.setDescription(newEntity.getDescription());

            if (newEntity.getEpisodes() != null) {
                List<EpisodeEntity> episodesToAdd = newEntity.getEpisodes().stream().map(dto -> EpisodeEntity.builder().id(dto.getId()).build()).toList();
                seasonEntity.setEpisodesList(episodesToAdd);
            }

            SeasonEntity savedSeason = seasonRepository.save(seasonEntity);
            SeasonOneDto seasonOneDto = SeasonOneDto.build(savedSeason);

            try {
                // meiliSearchService.updateDocument("seasons", seasonOneDto.toString());
            } catch (Exception e) {
                logger.error("Error while updating document to MeiliSearch: " + e.getMessage());
            }

            return SeasonOneDto.build(seasonEntity);
        }
    }

    @Override
    public SeasonOneDto delete(Long id) {
        if (seasonRepository.findById(id).isEmpty()) {
            return null;
        } else {
            SeasonEntity seasonEntity = seasonRepository.findById(id).get();
            seasonRepository.delete(seasonEntity);

            try {
                // meiliSearchService.deleteDocument("seasons", id.toString());
            } catch (Exception e) {
                logger.error("Error while deleting document to MeiliSearch: " + e.getMessage());
            }

            return SeasonOneDto.build(seasonEntity);
        }
    }
}
