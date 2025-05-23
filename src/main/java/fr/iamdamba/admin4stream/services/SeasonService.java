package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.seasons.SeasonCreateDto;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonOneDto;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonUpdateDto;
import fr.iamdamba.admin4stream.entities.SeasonEntity;
import fr.iamdamba.admin4stream.repositories.SeasonRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeasonService implements ServiceInterface<SeasonOneDto, SeasonCreateDto, SeasonUpdateDto, Long> {
    @Autowired
    private SeasonRepository seasonRepository;

    @Override
    public SeasonOneDto save(SeasonCreateDto newEntity) {
        if (seasonRepository.existsByTitle(newEntity.getTitle())) {
            return null;
        } else {
            SeasonEntity seasonEntity = new SeasonEntity();
            seasonEntity.setNumber(newEntity.getNumber());
            seasonEntity.setTitle(newEntity.getTitle());
            seasonEntity.setDescription(newEntity.getDescription());
            seasonRepository.save(seasonEntity);

            return SeasonOneDto.build(seasonEntity);
        }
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
    public SeasonOneDto update(Long aLong, SeasonUpdateDto newEntity) {
        if (seasonRepository.findById(aLong).isEmpty()) {
            return null;
        } else {
            SeasonEntity seasonEntity = seasonRepository.findById(aLong).get();
            seasonEntity.setNumber(newEntity.getNumber());
            seasonEntity.setTitle(newEntity.getTitle());
            seasonEntity.setDescription(newEntity.getDescription());
            seasonRepository.save(seasonEntity);

            return SeasonOneDto.build(seasonEntity);
        }
    }

    @Override
    public SeasonOneDto delete(Long aLong) {
        if (seasonRepository.findById(aLong).isEmpty()) {
            return null;
        } else {
            SeasonEntity seasonEntity = seasonRepository.findById(aLong).get();
            seasonRepository.delete(seasonEntity);

            return SeasonOneDto.build(seasonEntity);
        }
    }
}
