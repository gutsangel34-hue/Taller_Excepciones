/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallerexcepciones;

/**
 *
 * @author ASUS
 */
public class Main5 {

    public static void main(String[] args) {

        Sensor sensor = new Sensor();

        try {
            int dato = sensor.leerDato();
            System.out.println("Dato leído: " + dato);
        } catch (ErrorLecturaException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Cerrando conexión con sensor");
        }

    }
}
