package com.example.campingrental.controller;

import com.example.campingrental.entity.Sprzet;
import com.example.campingrental.repo.SprzetRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sprzet")
public class SprzetController {

    private final SprzetRepo repo;

    public SprzetController(SprzetRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Sprzet> all() {
        return repo.findAll();
    }

    @PostMapping
    public Sprzet create(@RequestBody Sprzet sprzet) {
        return repo.save(sprzet);
    }

    @GetMapping("/{id}")
    public Sprzet one(@PathVariable Long id) {
        return repo.findById(id).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
