/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerexcepciones;

import java.util.ArrayList;

public class Almacen {

    private ArrayList<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public void venderProducto(String nombre, int cantidad)
            throws ProductoNoEncontradoException, StockAgotadoException {

        for (Producto p : productos) {

            if (p.nombre.equalsIgnoreCase(nombre)) {

                if (cantidad > p.stock) {
                    throw new StockAgotadoException("No hay suficiente stock");
                }

                p.stock -= cantidad;
                System.out.println("Venta realizada. Stock restante: " + p.stock);
                return;
            }
        }

        // Si no encontró el producto
        throw new ProductoNoEncontradoException("Producto no encontrado");
    }
}
