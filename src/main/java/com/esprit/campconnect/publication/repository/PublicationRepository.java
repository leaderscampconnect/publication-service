package com.esprit.campconnect.publication.repository;

import com.esprit.campconnect.publication.entity.Publication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PublicationRepository extends JpaRepository<Publication, Long> {

    List<Publication> findByForumId(Long forumId);

    List<Publication> findByAuteurEmail(String auteurEmail);
}