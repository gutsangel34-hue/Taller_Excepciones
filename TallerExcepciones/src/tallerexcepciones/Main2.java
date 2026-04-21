/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallerexcepciones;

/**
 *
 * @author ASUS
 */
public class Main2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 Usuario usuario = new Usuario("angelgmail.com", "123");

        try {
            usuario.validarDatos();
            System.out.println("Usuario válido");
        } catch (EmailInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (PasswordDebilException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}
