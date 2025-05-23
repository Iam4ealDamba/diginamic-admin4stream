package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.controller.interfaces.ControllerInterface;
import fr.iamdamba.admin4stream.dtos.subscribers.SubscriberCreateDto;
import fr.iamdamba.admin4stream.dtos.subscribers.SubscriberOneDto;
import fr.iamdamba.admin4stream.dtos.subscribers.SubscriberUpdateDto;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.SubscriberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/subscribers")
public class SubscriberController implements ControllerInterface<SubscriberCreateDto, SubscriberUpdateDto> {
    @Autowired
    private SubscriberService subscriberService;

    @Override
    @GetMapping
    public ResponseEntity all() {
        return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", subscriberService.findAll()));
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity one(@PathVariable Long id) {
        Optional<SubscriberOneDto> subscriber = Optional.ofNullable(subscriberService.findById(id));

        if (subscriber.isPresent()) {
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", subscriber.get()));
        } else {
            return ResponseEntity.status(400).body(new ResponseModel(400, "Subscriber not found", null));
        }
    }

    @Override
    @PostMapping
    public ResponseEntity create(@RequestBody SubscriberCreateDto subscriberCreateDto) {
        Optional<SubscriberOneDto> subscriber = Optional.ofNullable(subscriberService.save(subscriberCreateDto));

        if (subscriber.isPresent()) {
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", subscriber.get()));
        } else {
            return ResponseEntity.status(400).body(new ResponseModel(400, "Subscriber not found", null));
        }
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody SubscriberUpdateDto subscriberUpdateDto) {
        Optional<SubscriberOneDto> subscriber = Optional.ofNullable(subscriberService.update(id, subscriberUpdateDto));

        if (subscriber.isPresent()) {
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", subscriber.get()));
        } else {
            return ResponseEntity.status(400).body(new ResponseModel(400, "Subscriber not found", null));
        }
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        Optional<SubscriberOneDto> subscriber = Optional.ofNullable(subscriberService.delete(id));

        if (subscriber.isPresent()) {
            return ResponseEntity.ok(new ResponseModel(200, "Subscriber num." + id + " has been deleted", null));
        } else {
            return ResponseEntity.status(400).body(new ResponseModel(400, "Subscriber not found", null));
        }
    }
}
