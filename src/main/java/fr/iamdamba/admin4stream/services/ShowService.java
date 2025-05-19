package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.shows.ShowCreateDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowOneDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowUpdateDTO;
import fr.iamdamba.admin4stream.entities.Show;
import fr.iamdamba.admin4stream.repositories.ShowRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShowService implements ServiceInterface<ShowOneDTO, ShowCreateDTO, ShowUpdateDTO, Long> {
    @Autowired
    private ShowRepository showRepository;

    /**
     * @param newEntity
     * @return
     */
    @Override
    public ShowOneDTO save(ShowCreateDTO newEntity) {
        Optional<Show> show = Optional.ofNullable(showRepository.findByTitle(newEntity.getTitle()));
        if (show.isPresent()) {
            return null;
        } else {
            Show showEntity = new Show();
            showEntity.setTitle(newEntity.getTitle());
            showEntity.setDescription(newEntity.getDescription());
            showEntity.setDuration(newEntity.getDuration());
            showEntity.setYear(newEntity.getYear());
            showEntity.setRating(newEntity.getRating());
            showEntity.setImage(newEntity.getImage());
            showRepository.save(showEntity);

            return ShowOneDTO.build(showEntity);
        }
    }

    /**
     * @return
     */
    @Override
    public List<ShowOneDTO> findAll() {
        return showRepository.findAll().stream().map(ShowOneDTO::build).toList();
    }

    /**
     * @param id
     * @return
     */
    @Override
    public ShowOneDTO findById(Long id) {
        Optional<Show> show = showRepository.findById(id);
        if (show.isPresent()) {
            return ShowOneDTO.build(show.get());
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
    public ShowOneDTO update(Long id, ShowUpdateDTO newEntity) {
        Optional<Show> show = showRepository.findById(id);
        if (show.isPresent()) {
            Show showEntity = show.get();
            showEntity.setTitle(newEntity.getTitle());
            showEntity.setDescription(newEntity.getDescription());
            showEntity.setDuration(newEntity.getDuration());
            showEntity.setYear(newEntity.getYear());
            showEntity.setRating(newEntity.getRating());
            showEntity.setImage(newEntity.getImage());
            showRepository.save(showEntity);
            return ShowOneDTO.build(showEntity);
        } else {
            return null;
        }
    }

    /**
     * @param id
     * @return
     */
    @Override
    public ShowOneDTO delete(Long id) {
        Optional<Show> show = showRepository.findById(id);
        if (show.isPresent()) {
            showRepository.delete(show.get());
            return ShowOneDTO.build(show.get());
        } else {
            return null;
        }
    }
}
