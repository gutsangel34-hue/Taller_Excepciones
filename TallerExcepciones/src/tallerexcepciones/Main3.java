/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallerexcepciones;

/**
 *
 * @author ASUS
 */
public class Main3 {

    public static void main(String[] args) {

        Almacen almacen = new Almacen();

        almacen.agregarProducto(new Producto("Laptop", 5));
        almacen.agregarProducto(new Producto("Mouse", 10));

        try {
            almacen.venderProducto("Laptop", 10); // provoca error de stock
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (StockAgotadoException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}
