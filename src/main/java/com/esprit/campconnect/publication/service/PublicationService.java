package com.esprit.campconnect.publication.service;
import com.esprit.campconnect.publication.dto.PublicationDetailsDto;
import com.esprit.campconnect.publication.entity.Publication;
import com.esprit.campconnect.publication.exception.PublicationNotFoundException;
import com.esprit.campconnect.publication.feign.CommentaireClient;
import com.esprit.campconnect.publication.repository.PublicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublicationService {

    private final PublicationRepository repository;
    private final CommentaireClient commentaireClient;

    public PublicationService(PublicationRepository repository,
                              CommentaireClient commentaireClient) {
        this.repository = repository;
        this.commentaireClient = commentaireClient;
    }

    public Publication ajouter(Publication publication) {
        return repository.save(publication);
    }

    public List<Publication> afficherTout() {
        return repository.findAll();
    }

    public Publication afficherParId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PublicationNotFoundException(id));
    }

    public Publication modifier(Long id, Publication newPublication) {
        Publication publication = afficherParId(id);

        publication.setTitre(newPublication.getTitre());
        publication.setContenu(newPublication.getContenu());
        publication.setAuteurEmail(newPublication.getAuteurEmail());
        publication.setAuteurNom(newPublication.getAuteurNom());
        publication.setForumId(newPublication.getForumId());

        return repository.save(publication);
    }

    public void supprimer(Long id) {
        repository.deleteById(id);
    }

    public PublicationDetailsDto getWithCommentaires(Long id) {
        Publication publication = afficherParId(id);
        var commentaires = commentaireClient.getCommentaires(id);

        return new PublicationDetailsDto(publication, commentaires);
    }
}