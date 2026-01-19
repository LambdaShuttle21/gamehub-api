package es.dam.gamehub.config;

import es.dam.gamehub.model.Videojuego;
import es.dam.gamehub.repository.VideojuegoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(VideojuegoRepository repository) {
        return args -> {

            if (repository.count() == 0) {

                repository.save(Videojuego.builder()
                        .titulo("The Legend of Zelda: Breath of the Wild")
                        .genero("Aventura")
                        .desarrolladora("Nintendo")
                        .anioLanzamiento(2017)
                        .precio(59.99)
                        .multiplayer(true)
                        .build());

                repository.save(Videojuego.builder()
                        .titulo("Elden Ring")
                        .genero("RPG")
                        .desarrolladora("FromSoftware")
                        .anioLanzamiento(2022)
                        .precio(69.99)
                        .multiplayer(true)
                        .build());

                repository.save(Videojuego.builder()
                        .titulo("Portal 2")
                        .genero("Puzzle")
                        .desarrolladora("Valve")
                        .anioLanzamiento(2011)
                        .precio(9.99)
                        .multiplayer(true)
                        .build());

                repository.save(Videojuego.builder()
                        .titulo("The Witcher 3: Wild Hunt")
                        .genero("RPG")
                        .desarrolladora("CD Projekt Red")
                        .anioLanzamiento(2015)
                        .precio(39.99)
                        .multiplayer(false)
                        .build());

                repository.save(Videojuego.builder()
                        .titulo("Minecraft")
                        .genero("Sandbox")
                        .desarrolladora("Mojang")
                        .anioLanzamiento(2011)
                        .precio(26.95)
                        .multiplayer(true)
                        .build());
            }
        };
    }
}
