package br.com.camilaferreiranas.url_shortner.model.entities;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document(collection = "url")
@Data
public class Url {



    @Id
    private String id;


    private String originalUrl;

    private String shortUrl;


}
