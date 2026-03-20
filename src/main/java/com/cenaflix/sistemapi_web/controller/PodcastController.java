package com.cenaflix.sistemapi_web.controller;

import com.cenaflix.sistemapi_web.model.Podcast;
import com.cenaflix.sistemapi_web.repository.PodcastRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/podcasts")
public class PodcastController {

    @Autowired
    private PodcastRepository repository;

    @PostMapping
    public Podcast salvar(@RequestBody Podcast podcast) {
        // Isso aqui pega os dados do JavaScript e salva no MySQL automaticamente!
        return repository.save(podcast); 
    }
}
