/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerexcepciones;

/**
 *
 * @author ASUS
 */
public class Circulo extends Figura {

    private double radio;

    public Circulo(double radio) throws DimensionInvalidaException {
        if (radio <= 0) {
            throw new DimensionInvalidaException("El radio debe ser mayor que 0");
        }
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}
