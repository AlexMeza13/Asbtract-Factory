/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.OneSignal;

import uabc.inc.analisisabstraccion.Interfaces.Notificador;

/**
 *
 * @author alexm
 */
public class OneSignalNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[OneSignal] Push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Push exitoso via OneSignal");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[OneSignal] Verificando conexion API...");
        return true;
    }
}