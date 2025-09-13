/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.Twilio;

import uabc.inc.analisisabstraccion.Interfaces.Notificador;

/**
 *
 * @author alexm
 */
public class TwilioNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Twilio] Enviando SMS a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("SMS enviado exitosamente via Twilio");

    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Twilio] Verificando conexion Api...");
        return true;
    }
}
