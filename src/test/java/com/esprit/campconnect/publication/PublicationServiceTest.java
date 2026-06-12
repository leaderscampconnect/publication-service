package com.esprit.campconnect.publication;

import com.esprit.campconnect.publication.entity.Publication;
import com.esprit.campconnect.publication.exception.PublicationNotFoundException;
import com.esprit.campconnect.publication.feign.CommentaireClient;
import com.esprit.campconnect.publication.repository.PublicationRepository;
import com.esprit.campconnect.publication.service.PublicationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PublicationServiceTest {

    @Mock
    private PublicationRepository repository;

    @Mock
    private CommentaireClient commentaireClient;

    @InjectMocks
    private PublicationService publicationService;

    @Test
    void afficherParId_shouldThrowPublicationNotFoundException_whenNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(PublicationNotFoundException.class, () -> publicationService.afficherParId(1L));
    }

    @Test
    void getWithCommentaires_shouldReturnDetailsDto_whenPublicationExists() {
        Publication publication = new Publication();
        publication.setId(1L);
        publication.setTitre("Titre");

        when(repository.findById(1L)).thenReturn(Optional.of(publication));
        when(commentaireClient.getCommentaires(1L)).thenReturn(java.util.List.of());

        var details = publicationService.getWithCommentaires(1L);

        assertEquals(1L, details.getPublication().getId());
        assertTrue(details.getCommentaires().isEmpty());
    }
}
