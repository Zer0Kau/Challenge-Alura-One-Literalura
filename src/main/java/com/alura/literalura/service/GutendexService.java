package com.alura.literalura.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GutendexService {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String API_URL = "https://gutendex.com/books/?search=";

    public String buscarLivro(String nomeLivro) {
        // Causa Técnica: O espaço no nome do livro precisa ser substituído por '%20' para ser válido na URL.
        String url = API_URL + nomeLivro.replace(" ", "%20");
        return restTemplate.getForObject(url, String.class);
    }
}