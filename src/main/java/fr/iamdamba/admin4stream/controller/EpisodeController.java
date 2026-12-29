package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeCreateDTO;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeOneDTO;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeUpdateDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieSearchDto;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.repositories.EpisodeRepository;
import fr.iamdamba.admin4stream.services.EpisodeService;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/episodes")
public class EpisodeController implements ControllerInterface<EpisodeCreateDTO, EpisodeUpdateDTO> {
    @Autowired
    EpisodeService episodeService;

    /**
     * Get all episodes
     *
     * @return
     */
    @Override
    @GetMapping
    public ResponseEntity all() {
        try {
            List<EpisodeOneDTO> episodes = episodeService.findAll();
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", episodes));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Get one episode
     *
     * @param id
     * @return
     */
    @Override
    @GetMapping("/{id}")
    public ResponseEntity one(@PathVariable Long id) {
        try {
            Optional<EpisodeOneDTO> episode = Optional.ofNullable(episodeService.findById(id));

            if (episode.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", episode.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Episode not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Save one episode
     *
     * @param create
     * @return
     */
    @Override
    @PostMapping()
    public ResponseEntity create(@RequestBody EpisodeCreateDTO create) {
        try {
            Optional<EpisodeOneDTO> episode = Optional.ofNullable(episodeService.save(create));

            if (episode.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", episode.get()));
            } else {
               return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ResponseModel(400, "Episode not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Update one episode
     *
     * @param id
     * @param update
     * @return
     */
    @Override
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody EpisodeUpdateDTO update) {
        try {
            Optional<EpisodeOneDTO> episode = Optional.ofNullable(episodeService.update(id, update));

            if (episode.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", episode.get()));
            } else {
               return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ResponseModel(400, "Episode not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * Delete one episode
     *
     * @param id
     * @return
     */
    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        try {
            Optional<EpisodeOneDTO> episode = Optional.ofNullable(episodeService.delete(id));

            if (episode.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Episode num." + id + " has been deleted", null));
            } else {
               return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ResponseModel(400, "Episode not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }
}
