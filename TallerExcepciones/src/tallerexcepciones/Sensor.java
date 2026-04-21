/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerexcepciones;

/**
 *
 * @author ASUS
 */
import java.util.Random;

public class Sensor {

    public int leerDato() throws ErrorLecturaException {
        Random random = new Random();
        int valor = random.nextInt(100);

        // 20% de probabilidad de error
        if (valor < 20) {
            throw new ErrorLecturaException("Error de lectura del sensor");
        }

        return valor;
    }
}
