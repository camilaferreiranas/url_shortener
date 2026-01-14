package br.com.camilaferreiranas.url_shortner.controller;


import br.com.camilaferreiranas.url_shortner.model.dtos.UrlRequestDTO;
import br.com.camilaferreiranas.url_shortner.model.dtos.UrlResponseDTO;
import br.com.camilaferreiranas.url_shortner.service.UrlShortenerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/url")
@RestController
public class ShortnerUrlController {


    private final UrlShortenerService service;

    public ShortnerUrlController(UrlShortenerService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<UrlResponseDTO> shortUrl(@RequestBody UrlRequestDTO dto) {
        return ResponseEntity.ok(service.generateShortUrl(dto));

    }

    @GetMapping
    public ResponseEntity<UrlResponseDTO> getUrl(@RequestBody UrlRequestDTO dto) {
        return ResponseEntity.ok(service.retrieveOriginalUrl(dto));
    }
}
