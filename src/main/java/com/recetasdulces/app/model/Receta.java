package com.recetasdulces.app.model;

/**
 * Entidad de dominio que representa una Receta Dulce dentro del sistema.
 * Alineada con el diagrama de clases e historias de usuario del proyecto formativo.
 *
 * @author Briggyth Daniela Tellez Mogollon
 */
public class Receta {

    private Long id;
    private String titulo;
    private String categoria;
    private Integer tiempoPreparacion;
    private String dificultad;
    private String ingredientes;
    private String preparacion;
    private String autor;

    /**
     * Constructor por defecto requerido por Spring MVC para el enlace de formularios.
     */
    public Receta() {
    }

    /**
     * Constructor parametrizado para inicializar una receta completa.
     *
     * @param id                Identificador único de la receta.
     * @param titulo            Nombre comercial o descriptivo de la receta.
     * @param categoria         Categoría de repostería (Tortas, Galletas, Postres Fríos, etc.).
     * @param tiempoPreparacion Tiempo estimado en minutos.
     * @param dificultad        Nivel de complejidad (Fácil, Media, Alta).
     * @param ingredientes      Lista detallada de insumos.
     * @param preparacion       Instrucciones paso a paso.
     * @param autor             Nombre del usuario que publica la receta.
     */
    public Receta(Long id, String titulo, String categoria, Integer tiempoPreparacion,
                  String dificultad, String ingredientes, String preparacion, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.categoria = categoria;
        this.tiempoPreparacion = tiempoPreparacion;
        this.dificultad = dificultad;
        this.ingredientes = ingredientes;
        this.preparacion = preparacion;
        this.autor = autor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Integer getTiempoPreparacion() {
        return tiempoPreparacion;
    }

    public void setTiempoPreparacion(Integer tiempoPreparacion) {
        this.tiempoPreparacion = tiempoPreparacion;
    }

    public String getDificultad() {
        return dificultad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    public String getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(String ingredientes) {
        this.ingredientes = ingredientes;
    }

    public String getPreparacion() {
        return preparacion;
    }

    public void setPreparacion(String preparacion) {
        this.preparacion = preparacion;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
