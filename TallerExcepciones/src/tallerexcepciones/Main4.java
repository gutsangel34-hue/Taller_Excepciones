/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallerexcepciones;

/**
 *
 * @author ASUS
 */
public class Main4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Figura[] figuras = new Figura[3];

        try {
            figuras[0] = new Circulo(5);
        } catch (DimensionInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            figuras[1] = new Triangulo(10, 5);
        } catch (DimensionInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            figuras[2] = new Circulo(-3); // error
        } catch (DimensionInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Recorrer y calcular áreas
        for (Figura f : figuras) {
            if (f != null) {
                System.out.println("Área: " + f.calcularArea());
            }
        }
    }
}
