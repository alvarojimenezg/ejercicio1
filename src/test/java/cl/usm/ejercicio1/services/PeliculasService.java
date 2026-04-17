package cl.usm.ejercicio1.services;

import cl.usm.ejercicio1.entities.Pelicula;

import java.util.List;

public interface PeliculasService {
    List<Pelicula> getAllPeliculas();
    Pelicula createPelicula(Pelicula pelicula);
    List<Pelicula> filterPeliculasByEdad(String query);
}
