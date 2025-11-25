package com.nov25core.libro_y_autores.controllers;

import java.util.HashMap;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorLibros {
    private static HashMap<String, String> listaLibros = new HashMap<String, String>();

    public ControladorLibros() {
	listaLibros.put("Odisea", "Homero");	
	listaLibros.put("Don Quijote de la Mancha", "Miguel de Cervantes");
	listaLibros.put("El Código Da Vinci", "Dan Brown");		
	listaLibros.put("Alicia en el país de las maravillas", "Lewis Carroll");
	listaLibros.put("El Hobbit", "J.R.R. Tolkien");	
	listaLibros.put("El alquimista", "Paulo Coelho");	
    }

    //Médoto que retorna todos los libros disponibles
    @GetMapping("/libros")
    public String obtenerTodosLosLibros (Model model){
        model.addAttribute("libros", listaLibros.keySet());
        return "libros.jsp";
    }


    // Método que retorna información de un libro específico
    @GetMapping("/libros/{nombre}")
    public String obtenerInformacionDeLibro(@PathVariable("nombre") String nombre, Model model) {
        String autorEncontrado = null;
        String nombreLibroEncontrado = null;

        // Comparación ignorando mayúsculas/minúsculas
        for (String libro : listaLibros.keySet()) {
            if (libro.equalsIgnoreCase(nombre)) {
                autorEncontrado = listaLibros.get(libro);
                nombreLibroEncontrado = libro;
                break;
            }
        }

        if (autorEncontrado != null) {
            model.addAttribute("nombreLibro", nombreLibroEncontrado);
            model.addAttribute("nombreAutor", autorEncontrado);
        } else {
            model.addAttribute("mensaje", "El libro no se encuentra en nuestra lista.");
        }

        return "detalleLibro.jsp";
    }

    // Método que retorna el formulario para agregar un nuevo libro
    @GetMapping("/libros/formulario")
    public String formularioLibro() {
        return "formularioLibros.jsp";
    }

    // Método que procesa el formulario y agrega el libro
    @PostMapping("/procesa/libro")
    public String procesaLibro(@RequestParam("nombreLibro") String nombreLibro,
                               @RequestParam("nombreAutor") String nombreAutor) {
        listaLibros.put(nombreLibro, nombreAutor);
        return "redirect:/libros";
    }

    
}
