package com.architecture.coursservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class YouTubeService {

    @Autowired
    private WebClient webClient;

    /**
     * Extrait l'ID de la vidéo YouTube depuis une URL
     * 
     * @param url L'URL YouTube
     * @return L'ID de la vidéo
     */
    public String extractVideoId(String url) {
        if (url == null || url.isEmpty()) {
            return null;
        }

        // Pattern pour extraire l'ID de différents formats d'URL YouTube
        String pattern = "(?:youtube\\.com/watch\\?v=|youtu\\.be/|youtube\\.com/embed/)([^&?/]+)";
        Pattern compiledPattern = Pattern.compile(pattern);
        Matcher matcher = compiledPattern.matcher(url);

        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /**
     * Récupère les métadonnées d'une vidéo YouTube
     * Note: Nécessite une clé API YouTube configurée dans application.properties
     * 
     * @param videoId L'ID de la vidéo
     * @return Les métadonnées de la vidéo
     */
    public Mono<String> getVideoMetadata(String videoId) {
        // Cette méthode nécessite une clé API YouTube
        // Pour l'instant, on retourne juste l'ID
        // Dans une implémentation complète, on ferait un appel à l'API YouTube

        return Mono.just("Video ID: " + videoId);

        /*
         * Implémentation complète avec API Key:
         * String apiKey = "YOUR_API_KEY";
         * return webClient.get()
         * .uri(uriBuilder -> uriBuilder
         * .path("/videos")
         * .queryParam("part", "snippet,contentDetails,statistics")
         * .queryParam("id", videoId)
         * .queryParam("key", apiKey)
         * .build())
         * .retrieve()
         * .bodyToMono(String.class);
         */
    }

    /**
     * Valide si une URL est une URL YouTube valide
     * 
     * @param url L'URL à valider
     * @return true si l'URL est valide, false sinon
     */
    public boolean isValidYouTubeUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        return url.contains("youtube.com") || url.contains("youtu.be");
    }
}
