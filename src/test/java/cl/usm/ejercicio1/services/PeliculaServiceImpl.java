package cl.usm.ejercicio1.services;

import cl.usm.ejercicio1.entities.Pelicula;

import java.util.List;

public class PeliculaServiceImpl implements PeliculasService{
    @Override
    public List<Pelicula> getAllPeliculas() {
        return List.of();
    }

    @Override
    public Pelicula createPelicula(Pelicula pelicula) {
        return null;
    }

    @Override
    public List<Pelicula> filterPeliculasByEdad(String query) {
        return List.of();
    }
}
