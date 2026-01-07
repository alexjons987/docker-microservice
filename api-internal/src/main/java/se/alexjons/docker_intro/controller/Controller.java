package se.alexjons.docker_intro.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import se.alexjons.docker_intro.service.MessageService;

@RestController
public class Controller {

    private final MessageService messageService;

    public Controller(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/status")
    public ResponseEntity<?> getStatus() {
        return ResponseEntity.ok("INTERNAL OK");
    }

    @PostMapping("/db/add")
    public String add() {
        messageService.create("Hello from api-internal :)");
        return "Added new message! Total rows: " + messageService.count();
    }

    @GetMapping("/db/count")
    public String count() {
        return "Total rows: " + messageService.count();
    }
}
