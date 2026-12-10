package fr.simplon.domedespuys.config;

import fr.simplon.domedespuys.service.FileStorageService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@AllArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private FileStorageService fileStorageService;

    // Rend les fichiers du dossier "uploads" accessibles sur l'URL /uploads/<nom-du-fichier>
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String location = fileStorageService.getRoot().toUri().toString();
        // Le "/" final est indispensable : sans lui, Spring cherche les fichiers dans le dossier parent
        if (!location.endsWith("/")) {
            location += "/";
        }
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(location);
    }

}
