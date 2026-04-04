package com.SIS414.Emergentes;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/v1/movies")
public class PeliculasController {

    private List<Pelicula> movies = new ArrayList<>();

    public PeliculasController() {
        movies.add(new Pelicula("Godzilla (1954)", "Era Showa", "2h 55min"));
        movies.add(new Pelicula("Godzilla vs Biollante", "Era Heisei", "3h 01min"));
    }

    // ✅ GET → listar todas
    @GetMapping
    public List<Pelicula> getAllMovies() {
        return movies;
    }

    // ✅ GET → buscar
    @GetMapping("/buscar")
    public Pelicula buscar(@RequestParam String nombre) {
        return movies.stream()
                .filter(m -> m.nombre.equalsIgnoreCase(nombre))
                .findFirst()
                .orElse(null);
    }

    // ✅ POST → agregar película
    @PostMapping
    public Pelicula agregar(@RequestBody Pelicula nueva) {
        movies.add(nueva);
        return nueva;
    }
}