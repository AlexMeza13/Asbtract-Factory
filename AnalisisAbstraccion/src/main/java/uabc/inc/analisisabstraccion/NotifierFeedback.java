/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion;

import uabc.inc.analisisabstraccion.Interfaces.Notificador;

/**
 *
 * @author alexm
 */
public class NotifierFeedback implements Notificador {
    private Notificador main;
    private Notificador alt;

    public NotifierFeedback(Notificador main, Notificador alt) {
        this.main = main;
        this.alt = alt;
    }

    @Override
    public void enviar(String destinatario, String mensaje) {
        if (main.verificarConexion()) {
            main.enviar(destinatario, mensaje);
        } else {
            System.out.println("Falla principal, usaremos alternativo");
            alt.enviar(destinatario, mensaje);
        }
    }

    @Override
    public boolean verificarConexion() {
        return main.verificarConexion() || alt.verificarConexion();
    }
}
