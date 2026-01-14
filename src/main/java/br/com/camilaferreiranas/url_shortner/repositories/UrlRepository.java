package br.com.camilaferreiranas.url_shortner.repositories;

import br.com.camilaferreiranas.url_shortner.model.entities.Url;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UrlRepository extends MongoRepository<Url, UUID> {

    Optional<Url> findByShortUrl(String shortUrl);
}
