# Plataforma Web de Recetas Dulces - Módulo Spring Boot

**Evidencia:** GA7-220501096-AA3-EV01 - Codificación de módulos del software stand-alone, web y móvil  
**Aprendiz:** Briggyth Daniela Téllez Mogollón  
**Programa:** Análisis y Desarrollo de Software (ADSO) - Ficha 3336221  

## Descripción
Módulo web codificado aplicando el framework **Spring Boot (Spring MVC + Thymeleaf)** bajo estándares de codificación Java (camelCase, separación por capas `model`, `service`, `controller` y documentación Javadoc).

## Arquitectura del Módulo
- `RecetasDulcesApplication.java`: Clase principal de arranque de Spring Boot.
- `model/Receta.java`: Entidad de dominio alineada con los artefactos previos del proyecto formativo.
- `service/RecetaService.java`: Lógica de negocio para registro, consulta, filtrado y eliminación de recetas.
- `controller/RecetaController.java`: Controlador MVC con rutas HTTP (`@GetMapping`, `@PostMapping`).
- `resources/templates/index.html`: Vista dinámica implementada con Thymeleaf.

## Ejecución
1. Abrir la carpeta `recetas-dulces-springboot` en NetBeans, IntelliJ IDEA o VS Code como proyecto Maven.
2. Ejecutar `RecetasDulcesApplication.java` (o mediante consola `mvn spring-boot:run`).
3. Ingresar en el navegador a: `http://localhost:8080/`
