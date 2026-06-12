package com.esprit.campconnect.publication.entity;

import jakarta.persistence.*;

import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Publication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    @Column(length = 3000)
    private String contenu;

    private String auteurEmail;
    private String auteurNom;

    private Integer likesCount = 0;
    private Integer vuesCount = 0;

    private LocalDateTime dateCreation;

    private Long forumId;

    @PrePersist
    public void prePersist() {
        if (dateCreation == null) {
            dateCreation = LocalDateTime.now();
        }
        if (likesCount == null) {
            likesCount = 0;
        }
        if (vuesCount == null) {
            vuesCount = 0;
        }
    }
}