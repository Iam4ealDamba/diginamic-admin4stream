package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeCreateDTO;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeOneDTO;
import fr.iamdamba.admin4stream.dtos.episodes.EpisodeUpdateDTO;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.repositories.EpisodeRepository;
import fr.iamdamba.admin4stream.services.EpisodeService;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/episode")
public class EpisodeController implements ControllerInterface<EpisodeCreateDTO, EpisodeUpdateDTO> {
    @Autowired
    EpisodeService episodeService;

    @Override
    @GetMapping
    public ResponseEntity all() {
        try {
            List<EpisodeOneDTO> episodes = episodeService.findAll();
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", episodes));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity one(@PathVariable Long id) {
        try {
            Optional<EpisodeOneDTO> episode = Optional.ofNullable(episodeService.findById(id));

            if (episode.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", episode.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Episode not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    @Override
    @PostMapping("/{id}")
    public ResponseEntity create(@PathVariable Long id, EpisodeCreateDTO create) {
        try {
            Optional<EpisodeOneDTO> episode = Optional.ofNullable(episodeService.save(create));

            if (episode.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", episode.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Episode not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody EpisodeUpdateDTO update) {
        try {
            Optional<EpisodeOneDTO> episode = Optional.ofNullable(episodeService.update(id, update));

            if (episode.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", episode.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Episode not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        try {
            Optional<EpisodeOneDTO> episode = Optional.ofNullable(episodeService.delete(id));

            if (episode.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Episode n." + id + " has been deleted", null));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Episode not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }
}
