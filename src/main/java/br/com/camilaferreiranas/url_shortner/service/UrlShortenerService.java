package br.com.camilaferreiranas.url_shortner.service;

import br.com.camilaferreiranas.url_shortner.model.dtos.UrlRequestDTO;
import br.com.camilaferreiranas.url_shortner.model.dtos.UrlResponseDTO;

public interface UrlShortenerService {


    UrlResponseDTO generateShortUrl(UrlRequestDTO dto);
    UrlResponseDTO retrieveOriginalUrl(UrlRequestDTO dto);
}
