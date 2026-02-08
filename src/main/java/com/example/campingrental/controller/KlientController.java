package com.example.campingrental.controller;

import com.example.campingrental.entity.Klient;
import com.example.campingrental.repo.KlientRepo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/klienci")
public class KlientController {

    private static final Logger logger = LogManager.getLogger(KlientController.class);

    @Value("${app.profileName}")
    private String profile;

    private final KlientRepo repo;
    private final SimpMessagingTemplate ws;

    public KlientController(KlientRepo repo, SimpMessagingTemplate ws) {
        this.repo = repo;
        this.ws = ws;
    }

    @GetMapping
    public List<Klient> all() {
        logger.info("Pobrano liste klientow");
        return repo.findAll();
    }

    @PostMapping
    public Klient create(@RequestBody Klient klient) {
        logger.info("Dodano klienta: {} {}", klient.getImie(), klient.getNazwisko());
        Klient saved = repo.save(klient);

        ws.convertAndSend("/topic/klienci", "Dodano klienta id=" + saved.getId());
        logger.info("WebSocket: wyslano info o dodaniu klienta id={}", saved.getId());

        return saved;
    }

    @GetMapping("/{id}")
    public Klient one(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }

    @GetMapping("/profile")
    public String profile() {
        logger.info("Aktywny profil: {}", profile);
        return profile;
    }
}
