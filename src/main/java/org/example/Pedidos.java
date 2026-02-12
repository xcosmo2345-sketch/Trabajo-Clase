package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pedidos {
    private String codigo;
    private String fecha;
    private List<Productos> lproductos;

    public Pedidos() {

    }

    public Pedidos(String codigo, String fecha) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.lproductos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void crear(Productos producto )
    {
        this.codigo = codigo;
        this.fecha = fecha;
        this.lproductos = new ArrayList<>();
    }
    public void agregar(Productos producto)
    {
        lproductos.add(producto);
        System.out.println("  + Producto agregado: " + producto.getNombre());
    }
    public void mostrarDetalle()
    {

        System.out.println("Código: " + codigo);
        System.out.println("Fecha: " + fecha);
        System.out.println("Productos:");
        for (Productos p : lproductos) {
            System.out.println("  - " + p); // usa el toString de Productos
        }
    }
}
