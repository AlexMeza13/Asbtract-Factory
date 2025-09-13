/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.Firebase;

import uabc.inc.analisisabstraccion.Firebase.FirebaseConfigurador;
import uabc.inc.analisisabstraccion.Interfaces.NotificacionFactory;
import uabc.inc.analisisabstraccion.Interfaces.Plantilla;
import uabc.inc.analisisabstraccion.Interfaces.Notificador;
import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class FirebaseFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new FirebaseNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new FirebaseConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new FirebasePlantilla();
    }
}