package cl.usm.ejercicio1.repositories;

import cl.usm.ejercicio1.entities.Pelicula;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PeliculasRepository extends MongoRepository<Pelicula, String> {
}
