package com.esprit.campconnect.publication.controller;

import com.esprit.campconnect.publication.dto.PublicationDetailsDto;
import com.esprit.campconnect.publication.entity.Publication;
import com.esprit.campconnect.publication.service.PublicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/publications")
public class PublicationController {

    private final PublicationService service;

    public PublicationController(PublicationService service) {
        this.service = service;
    }

    @PostMapping
    public Publication ajouter(@RequestBody Publication publication) {
        return service.ajouter(publication);
    }

    @GetMapping
    public List<Publication> afficherTout() {
        return service.afficherTout();
    }

    @GetMapping("/{id}")
    public Publication afficherParId(@PathVariable Long id) {
        return service.afficherParId(id);
    }

    @PutMapping("/{id}")
    public Publication modifier(@PathVariable Long id, @RequestBody Publication publication) {
        return service.modifier(id, publication);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        service.supprimer(id);
    }

    @GetMapping("/{id}/details")
    public PublicationDetailsDto getDetails(@PathVariable Long id) {
        return service.getWithCommentaires(id);
    }
}