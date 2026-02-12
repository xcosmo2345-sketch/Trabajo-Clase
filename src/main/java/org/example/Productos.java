package org.example;

import java.util.List;

public class Productos {

    private String precio;
    private String nombre;
    private String cantidad;

    public Productos() {

    }

    public Productos(String precio, String nombre, String cantidad) {
        this.precio = precio;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "Productos/" +
                "precio='" + precio + '\'' +
                ", nombre='" + nombre + '\'' +
                ", codigo='" + cantidad + '\'' +
                '/';
    }
}
