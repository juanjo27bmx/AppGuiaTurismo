package unc.edu.pe.appguiaturismo.Model;

import java.io.Serializable;
import java.util.List;

public class Lugar implements Serializable {
    private int id;
    private String nombre;
    private String descripcion;
    private List<Integer> imagenes;
    private boolean esFavorito;

    public Lugar(int id, String nombre, String descripcion, List<Integer> imagenes) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagenes = imagenes;
        this.esFavorito = false;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public List<Integer> getImagenes() { return imagenes; }

    public boolean isEsFavorito() { return esFavorito; }
    public void setEsFavorito(boolean esFavorito) { this.esFavorito = esFavorito; }
}