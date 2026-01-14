package br.com.camilaferreiranas.url_shortner.service;


import br.com.camilaferreiranas.url_shortner.exceptions.UrlNotFoundException;
import br.com.camilaferreiranas.url_shortner.model.dtos.UrlRequestDTO;
import br.com.camilaferreiranas.url_shortner.model.dtos.UrlResponseDTO;
import br.com.camilaferreiranas.url_shortner.model.entities.Url;
import br.com.camilaferreiranas.url_shortner.repositories.UrlRepository;
import br.com.camilaferreiranas.url_shortner.util.ShortIdGenerator;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UrlShortenerServiceImpl implements UrlShortenerService {

    private final UrlRepository repository;
    private static final String BASE_URL = "xpto.com.br/";

    public UrlShortenerServiceImpl(UrlRepository repository) {
        this.repository = repository;
    }


    @Override
    public UrlResponseDTO generateShortUrl(UrlRequestDTO dto) {
        String shortUrl = BASE_URL.concat(ShortIdGenerator.generate());
        Url urlToSave = new Url();


        urlToSave.setOriginalUrl(dto.url());
        urlToSave.setShortUrl(shortUrl);

        var url =  repository.save(urlToSave);
        return new UrlResponseDTO(url.getOriginalUrl(), url.getShortUrl()) ;
    }


    @Override
    public UrlResponseDTO retrieveOriginalUrl(UrlRequestDTO dto) {
        Url url = repository.findByShortUrl(dto.url()).orElseThrow(() -> new UrlNotFoundException("A URL nao foi encontrada"));
        return new UrlResponseDTO(url.getOriginalUrl(), url.getShortUrl());
    }
}
