package fr.iamdamba.admin4stream.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping
    public String test() {
        return "test";
    }

    @PostMapping
    public String postTest(@RequestBody String body) {
        return body;
    }
}
