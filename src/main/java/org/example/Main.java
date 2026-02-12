package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Productos p1 = new Productos("3000", "Arroz", "2");
        Productos p2 = new Productos(" 4500", "Leche", "1");
        Productos p3 = new Productos("2000", "Sal", "3");

        Pedidos pedido = new Pedidos("1","11/02/26");
        //Pedidos pedido1 = new Pedidos("2","11/02/26");
        //pedido1.agregar(p2);
        pedido.agregar(p1);
        pedido.agregar(p2);
        pedido.agregar(p3);

        pedido.mostrarDetalle();
        //pedido1.mostrarDetalle();

    }
}