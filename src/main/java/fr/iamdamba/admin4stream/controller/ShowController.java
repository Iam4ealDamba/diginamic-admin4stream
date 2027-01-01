package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.shows.ShowCreateDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowOneDTO;
import fr.iamdamba.admin4stream.dtos.shows.ShowUpdateDTO;
import fr.iamdamba.admin4stream.dtos.shows.projection.ShowSearchProjection;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/shows")
public class ShowController implements ControllerInterface<ShowCreateDTO, ShowUpdateDTO> {
    @Autowired
    private ShowService showService;

    @PostMapping("/search")
    public ResponseEntity search(@RequestParam String search, @PageableDefault(size = 10) Pageable pageable) {
        try {
            Page<ShowSearchProjection> result = showService.search(search, pageable);
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", result));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }


    /**
     * @return
     */
    @Override
    @GetMapping
    public ResponseEntity all() {
        try {
            List<ShowOneDTO> shows = showService.findAll();
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", shows));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * @param id
     * @return
     */
    @Override
    @GetMapping("/{id}")
    public ResponseEntity one(@PathVariable Long id) {
        try {
            Optional<ShowOneDTO> show = Optional.ofNullable(showService.findById(id));

            if (show.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", show.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Show not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * @param showCreateDTO
     * @return
     */
    @Override
    @PostMapping()
    public ResponseEntity create(@RequestBody ShowCreateDTO showCreateDTO) {
        try {
            Optional<ShowOneDTO> show = Optional.ofNullable(showService.save(showCreateDTO));

            if (show.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", show.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Show not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * @param id
     * @param showUpdateDTO
     * @return
     */
    @Override
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody ShowUpdateDTO showUpdateDTO) {
        try {
            Optional<ShowOneDTO> show = Optional.ofNullable(showService.update(id, showUpdateDTO));

            if (show.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", show.get()));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Show not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    /**
     * @param id
     * @return
     */
    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        try {
            Optional<ShowOneDTO> show = Optional.ofNullable(showService.delete(id));

            if (show.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Show num." + id + " has been deleted", null));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new ResponseModel(400, "Show not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }
}
