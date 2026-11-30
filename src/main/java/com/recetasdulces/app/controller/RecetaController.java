package com.recetasdulces.app.controller;

import com.recetasdulces.app.model.Receta;
import com.recetasdulces.app.service.RecetaService;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador web MVC encargado de gestionar las rutas HTTP del módulo de Recetas Dulces.
 * Utiliza anotaciones estándar de Spring Framework (@GetMapping, @PostMapping).
 *
 * @author Briggyth Daniela Tellez Mogollon
 */
@Controller
@RequestMapping("/")
public class RecetaController {

    private final RecetaService recetaService;

    /**
     * Inyección de dependencias por constructor (buena práctica recomendada en Spring).
     *
     * @param recetaService Servicio de gestión de recetas.
     */
    public RecetaController(RecetaService recetaService) {
        this.recetaService = recetaService;
    }

    /**
     * Muestra la vista principal con el catálogo de recetas dulces y filtros activos.
     *
     * @param categoria Filtro opcional por categoría.
     * @param busqueda  Filtro opcional por nombre de receta.
     * @param model     Modelo de Spring para transferir atributos a la vista Thymeleaf.
     * @return Nombre de la plantilla HTML 'index'.
     */
    @GetMapping
    public String listarRecetas(
            @RequestParam(name = "categoria", required = false, defaultValue = "Todas") String categoria,
            @RequestParam(name = "busqueda", required = false, defaultValue = "") String busqueda,
            Model model) {

        List<Receta> recetasFiltradas = recetaService.filtrarRecetas(categoria, busqueda);
        model.addAttribute("recetas", recetasFiltradas);
        model.addAttribute("categoriaSeleccionada", categoria);
        model.addAttribute("busquedaActual", busqueda);
        model.addAttribute("nuevaReceta", new Receta());
        return "index";
    }

    /**
     * Procesa el envío del formulario para registrar una nueva receta dulce.
     *
     * @param nuevaReceta        Objeto enlazado automáticamente desde los campos del formulario.
     * @param redirectAttributes Atributos flash para mostrar notificaciones tras redirección.
     * @return Redirección a la vista principal.
     */
    @PostMapping("/recetas/guardar")
    public String guardarReceta(@ModelAttribute("nuevaReceta") Receta nuevaReceta,
                                RedirectAttributes redirectAttributes) {
        if (nuevaReceta.getTitulo() == null || nuevaReceta.getTitulo().trim().isEmpty()
                || nuevaReceta.getIngredientes() == null || nuevaReceta.getIngredientes().trim().isEmpty()
                || nuevaReceta.getPreparacion() == null || nuevaReceta.getPreparacion().trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("mensajeError", "Todos los campos obligatorios deben estar diligenciados.");
            return "redirect:/";
        }

        if (nuevaReceta.getTiempoPreparacion() == null || nuevaReceta.getTiempoPreparacion() <= 0) {
            nuevaReceta.setTiempoPreparacion(30);
        }

        recetaService.guardarReceta(nuevaReceta);
        redirectAttributes.addFlashAttribute("mensajeExito",
                "La receta '" + nuevaReceta.getTitulo().trim() + "' se registró correctamente en el sistema.");
        return "redirect:/";
    }

    /**
     * Elimina una receta existente según su identificador.
     *
     * @param id                 ID de la receta a eliminar.
     * @param redirectAttributes Mensaje de confirmación para el usuario.
     * @return Redirección al catálogo principal.
     */
    @GetMapping("/recetas/eliminar/{id}")
    public String eliminarReceta(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        boolean eliminada = recetaService.eliminarPorId(id);
        if (eliminada) {
            redirectAttributes.addFlashAttribute("mensajeExito", "Receta eliminada del catálogo.");
        } else {
            redirectAttributes.addFlashAttribute("mensajeError", "No se encontró la receta solicitada.");
        }
        return "redirect:/";
    }
}
