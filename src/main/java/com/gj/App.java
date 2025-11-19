package com.gj;


public class App 
{
    public static void main( String[] args )
    {
        Comida comidad = new Comida("Hamburguesa", 50.0);
        Electronico electronico = new Electronico("Televisor", 5000.0);
        Ropa ropa = new Ropa("Camisa", 300.0);
        Inventario inventario = new Inventario();
        inventario.agregarProducto(comidad);
        inventario.agregarProducto(electronico);
        inventario.agregarProducto(ropa);
        inventario.getProductos();




    }
}
