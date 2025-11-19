package com.gj;

import java.util.ArrayList;

public class Inventario {
    static ArrayList<Producto> productos = new ArrayList<>();
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public static void getProductos() {
        for(Producto producto : productos){
            System.out.println("Producto: " + producto.getNombre() + ", Precio: " + producto.getPrecio());
        }
    }


}
