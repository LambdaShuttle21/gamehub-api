package es.dam.gamehub.service;

import es.dam.gamehub.model.Videojuego;
import es.dam.gamehub.repository.VideojuegoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VideojuegoService {

    private final VideojuegoRepository repository;

    public VideojuegoService(VideojuegoRepository repository) {
        this.repository = repository;
    }

    public List<Videojuego> findAll() {
        return repository.findAll();
    }

    public Optional<Videojuego> findById(Long id) {
        return repository.findById(id);
    }

    public Videojuego save(Videojuego videojuego) {
        return repository.save(videojuego);
    }

    public Optional<Videojuego> update(Long id, Videojuego nuevo) {
        return repository.findById(id).map(v -> {
            v.setTitulo(nuevo.getTitulo());
            v.setGenero(nuevo.getGenero());
            v.setDesarrolladora(nuevo.getDesarrolladora());
            v.setAnioLanzamiento(nuevo.getAnioLanzamiento());
            v.setPrecio(nuevo.getPrecio());
            v.setMultiplayer(nuevo.getMultiplayer());
            return repository.save(v);
        });
    }

    public boolean deleteById(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
