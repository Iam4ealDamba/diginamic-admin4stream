package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonCreateDto;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonOneDto;
import fr.iamdamba.admin4stream.dtos.seasons.SeasonUpdateDto;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.SeasonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/seasons")
public class SeasonController implements ControllerInterface<SeasonCreateDto, SeasonUpdateDto> {
    @Autowired
    private SeasonService seasonService;


    @Override
    @GetMapping
    public ResponseEntity all() {
        try {
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", seasonService.findAll()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity one(@PathVariable Long id) {
        try {
            Optional<SeasonOneDto> season = Optional.ofNullable(seasonService.findById(id));

            if (season.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", season.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Season not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    @Override
    @PostMapping
    public ResponseEntity create(@RequestBody SeasonCreateDto seasonCreateDto) {
        try {
            Optional<SeasonOneDto> season = Optional.ofNullable(seasonService.save(seasonCreateDto));

            if (season.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", season.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Season not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody SeasonUpdateDto seasonUpdateDto) {
        try {
            Optional<SeasonOneDto> season = Optional.ofNullable(seasonService.update(id, seasonUpdateDto));

            if (season.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", season.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Season not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        try {
            Optional<SeasonOneDto> season = Optional.ofNullable(seasonService.delete(id));

            if (season.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Season num." + id + " has been deleted", null));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Season not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }
}
