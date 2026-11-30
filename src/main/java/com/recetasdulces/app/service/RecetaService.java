package com.recetasdulces.app.service;

import com.recetasdulces.app.model.Receta;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * Capa de servicio encargada de gestionar la lógica de negocio del módulo de Recetas Dulces.
 * Implementa operaciones CRUD (Crear, Consultar, Filtrar y Eliminar) siguiendo principios SOLID.
 *
 * @author Briggyth Daniela Tellez Mogollon
 */
@Service
public class RecetaService {

    private final List<Receta> repositorioRecetas = new ArrayList<>();
    private final AtomicLong generadorId = new AtomicLong(1);

    /**
     * Carga un catálogo inicial de recetas dulces al iniciar el contexto de Spring.
     */
    @PostConstruct
    public void inicializarDatos() {
        guardarReceta(new Receta(
                null,
                "Torta Tres Leches Tradicional",
                "Tortas y Ponqués",
                60,
                "Media",
                "4 huevos, 150g azúcar, 150g harina de trigo, 1 lata leche condensada, 1 lata leche evaporada, 200ml crema de leche",
                "Batir claras a punto de nieve, integrar yemas y azúcar, añadir harina tamizada y hornear 30 min a 180°C. Bañar en frío con la mezcla de tres leches.",
                "Briggyth Téllez"
        ));

        guardarReceta(new Receta(
                null,
                "Alfajores de Maicena y Arequipe",
                "Galletas",
                40,
                "Fácil",
                "200g fécula de maíz, 100g harina de trigo, 120g mantequilla, 80g azúcar pulverizada, 2 yemas, 250g arequipe, coco rallado",
                "Formar una masa suave sin amasar en exceso, estirar, cortar discos y hornear 10 min a 170°C. Unir de a dos con arequipe y pasar bordes por coco.",
                "Briggyth Téllez"
        ));

        guardarReceta(new Receta(
                null,
                "Mousse de Chocolate Semiamargo",
                "Postres Fríos",
                35,
                "Media",
                "200g chocolate semiamargo al 60%, 3 huevos frescos, 50g azúcar, 200ml crema de leche fría, 1 pizca de sal",
                "Fundir el chocolate a baño María, incorporar yemas templadas, mezclar de forma envolvente con la crema semimontada y las claras a punto de nieve. Refrigerar 3 horas.",
                "Briggyth Téllez"
        ));
    }

    /**
     * Registra una nueva receta asignándole un identificador único secuencial.
     *
     * @param receta Objeto Receta con los datos validados desde el controlador.
     * @return La receta almacenada con su ID asignado.
     */
    public Receta guardarReceta(Receta receta) {
        receta.setId(generadorId.getAndIncrement());
        if (receta.getAutor() == null || receta.getAutor().trim().isEmpty()) {
            receta.setAutor("Aprendiz ADSO");
        }
        repositorioRecetas.add(receta);
        return receta;
    }

    /**
     * Obtiene la lista completa de recetas registradas.
     *
     * @return Copia de la lista actual de recetas.
     */
    public List<Receta> listarTodas() {
        return new ArrayList<>(repositorioRecetas);
    }

    /**
     * Filtra las recetas según la categoría seleccionada o palabra clave en el título.
     *
     * @param categoria Categoría a filtrar (si es null o 'Todas', retorna el listado completo).
     * @param busqueda  Texto opcional para coincidencia en el título.
     * @return Lista filtrada de recetas.
     */
    public List<Receta> filtrarRecetas(String categoria, String busqueda) {
        return repositorioRecetas.stream()
                .filter(receta -> categoria == null || categoria.isBlank() || "Todas".equalsIgnoreCase(categoria)
                        || receta.getCategoria().equalsIgnoreCase(categoria.trim()))
                .filter(receta -> busqueda == null || busqueda.isBlank()
                        || receta.getTitulo().toLowerCase().contains(busqueda.trim().toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Busca una receta específica por su identificador único.
     *
     * @param id Identificador de la receta.
     * @return Optional con la receta encontrada o vacío si no existe.
     */
    public Optional<Receta> buscarPorId(Long id) {
        return repositorioRecetas.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst();
    }

    /**
     * Elimina una receta del listado por su identificador.
     *
     * @param id Identificador de la receta a eliminar.
     * @return true si fue eliminada; false en caso contrario.
     */
    public boolean eliminarPorId(Long id) {
        return repositorioRecetas.removeIf(r -> r.getId().equals(id));
    }
}
