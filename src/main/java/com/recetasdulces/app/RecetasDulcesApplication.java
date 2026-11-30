package com.recetasdulces.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de arranque de la aplicación Spring Boot.
 * Proyecto Formativo: Plataforma Web de Recetas Dulces.
 * Evidencia: GA7-220501096-AA3-EV01.
 *
 * @author Briggyth Daniela Tellez Mogollon
 * @version 1.0
 */
@SpringBootApplication
public class RecetasDulcesApplication {

    /**
     * Punto de entrada principal que levanta el servidor embebido de Spring Boot.
     *
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        SpringApplication.run(RecetasDulcesApplication.class, args);
    }
}
