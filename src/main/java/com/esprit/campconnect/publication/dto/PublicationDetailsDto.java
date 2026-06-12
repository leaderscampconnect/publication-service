package com.esprit.campconnect.publication.dto;

import com.esprit.campconnect.publication.entity.Publication;

import java.util.List;

public class PublicationDetailsDto {

    private Publication publication;
    private List<Object> commentaires;

    public PublicationDetailsDto() {
    }

    public PublicationDetailsDto(Publication publication, List<Object> commentaires) {
        this.publication = publication;
        this.commentaires = commentaires;
    }

    public Publication getPublication() {
        return publication;
    }

    public void setPublication(Publication publication) {
        this.publication = publication;
    }

    public List<Object> getCommentaires() {
        return commentaires;
    }

    public void setCommentaires(List<Object> commentaires) {
        this.commentaires = commentaires;
    }
}