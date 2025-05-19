package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.genres.GenreCreateDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreOneDTO;
import fr.iamdamba.admin4stream.dtos.genres.GenreUpdateDTO;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/genres")
public class GenreController implements ControllerInterface<GenreCreateDTO, GenreUpdateDTO> {
    @Autowired
    private GenreService genreService;

    @Override
    @GetMapping
    public ResponseEntity all() {
        try {
            List<GenreOneDTO> genres = genreService.findAll();
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genres));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity one(Long id) {
        try {
            Optional<GenreOneDTO> genre = Optional.ofNullable(genreService.findById(id));

            if (genre.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genre.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Genre not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    @Override
    @PostMapping("/{id}")
    public ResponseEntity create(@PathVariable Long id, GenreCreateDTO create) {
        try {
            Optional<GenreOneDTO> genre = Optional.ofNullable(genreService.save(create));

            if (genre.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genre.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Genre not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, GenreUpdateDTO update) {
        try {
            Optional<GenreOneDTO> genre = Optional.ofNullable(genreService.update(id, update));

            if (genre.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genre.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Genre not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        try {
            Optional<GenreOneDTO> genre = Optional.ofNullable(genreService.delete(id));

            if (genre.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", genre.get()));
            } else {
                return ResponseEntity.ok(new ResponseModel(400, "Genre not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, e.getMessage(), null));
        }
    }
}
