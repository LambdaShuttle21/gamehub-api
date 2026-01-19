package es.dam.gamehub.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "videojuegos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Videojuego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String genero;

    @Column(nullable = false)
    private String desarrolladora;

    @Column(nullable = false)
    private Integer anioLanzamiento;

    @Column(nullable = false)
    private Double precio;

    @Column(nullable = false)
    private Boolean multiplayer = false;
}
