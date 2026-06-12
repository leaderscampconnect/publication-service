package com.esprit.campconnect.publication.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "commentaire-service")
public interface CommentaireClient {

    @GetMapping("/commentaires/publication/{publicationId}")
    List<Object> getCommentaires(@PathVariable Long publicationId);
}