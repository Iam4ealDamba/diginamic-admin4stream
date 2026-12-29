package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.dtos.members.MemberOneDTO;
import fr.iamdamba.admin4stream.dtos.members.MemberSearchDto;
import fr.iamdamba.admin4stream.dtos.members.MemberUpdateDTO;
import fr.iamdamba.admin4stream.dtos.movies.MovieSearchDto;
import fr.iamdamba.admin4stream.models.ResponseModel;
import fr.iamdamba.admin4stream.services.MemberService;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    @Autowired
    MemberService memberService;

    @GetMapping
    public ResponseEntity all() {
        try {
            List<MemberOneDTO> members = memberService.findAll();
            return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", members));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    @PostMapping("/search")
    public ResponseEntity search(@RequestBody MemberSearchDto searchDto) {
        try {
            JSONObject result = memberService.search(searchDto);
            if (result != null) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", result.toMap()));
            } else {
               return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ResponseModel(400, "Member not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity one(@PathVariable Long id) {
        try {
            Optional<MemberOneDTO> member = Optional.ofNullable(memberService.findById(id));

            if (member.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", member.get()));
            } else {
               return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ResponseModel(400, "Member not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody MemberUpdateDTO update) {
        try {
            Optional<MemberOneDTO> member = Optional.ofNullable(memberService.update(id, update));

            if (member.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Request successful executed", member.get()));
            } else {
               return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ResponseModel(400, "Member not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        try {
            Optional<MemberOneDTO> member = Optional.ofNullable(memberService.delete(id));

            if (member.isPresent()) {
                return ResponseEntity.ok(new ResponseModel(200, "Member n." + id + " has been deleted", null));
            } else {
               return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(new ResponseModel(400, "Member not found", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ResponseModel(500, "An internal server error occurred", null));
        }
    }
}
