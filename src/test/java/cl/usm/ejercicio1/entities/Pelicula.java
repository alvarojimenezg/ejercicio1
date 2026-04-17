package cl.usm.ejercicio1.entities;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "peliculas")
public class Pelicula implements Serializable {

    @Id
    private String nombre;
    private String nombreAbr;
    private int edadMin;
    private String genero;

}
