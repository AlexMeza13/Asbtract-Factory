/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.Firebase;

import uabc.inc.analisisabstraccion.Interfaces.Notificador;

/**
 *
 * @author alexm
 */
public class FirebaseNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Firebase] Push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Push exitoso via Firebase");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Firebase] Verificando conexion API...");
        return true;
    }
}