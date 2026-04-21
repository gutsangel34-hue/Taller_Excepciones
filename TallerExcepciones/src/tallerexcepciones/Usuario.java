/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tallerexcepciones;

public class Usuario {

    private String email;
    private String password;

    public Usuario(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public void validarDatos() throws EmailInvalidoException, PasswordDebilException {

        // Validar email
        if (!email.contains("@") || !email.contains(".")) {
            throw new EmailInvalidoException("El email es inválido");
        }

        // Validar contraseña
        if (password.length() < 8 || !password.matches(".*\\d.*")) {
            throw new PasswordDebilException("La contraseña debe tener mínimo 8 caracteres y un número");
        }
    }
}