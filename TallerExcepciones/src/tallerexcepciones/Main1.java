/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallerexcepciones;

/**
 *
 * @author ASUS
 */

public class Main1 {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Angel", 100);

        try {
            cuenta.retirar(150);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
    
    

