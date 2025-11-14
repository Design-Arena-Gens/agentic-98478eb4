package edu.evaluacion.listadoble;

/**
 * Example domain object used in the doubly linked list.
 * Adjust fields as needed to match prior assignments.
 */
public class Elemento implements Identificable {
    private int id;
    private String nombre;
    private String descripcion;

    public Elemento(int id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre == null ? "" : nombre.trim();
        this.descripcion = descripcion == null ? "" : descripcion.trim();
    }

    @Override
    public int getId() {
        return id;
    }

    public int getIdValue() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre == null ? "" : nombre.trim();
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion == null ? "" : descripcion.trim();
    }

    @Override
    public String toString() {
        return "Elemento{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
