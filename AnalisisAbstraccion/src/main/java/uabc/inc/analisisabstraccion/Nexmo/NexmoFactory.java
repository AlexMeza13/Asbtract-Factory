/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.Nexmo;

import uabc.inc.analisisabstraccion.Nexmo.NexmoConfigurador;
import uabc.inc.analisisabstraccion.Interfaces.NotificacionFactory;
import uabc.inc.analisisabstraccion.Interfaces.Plantilla;
import uabc.inc.analisisabstraccion.Interfaces.Notificador;
import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class NexmoFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new NexmoNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new NexmoConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new NexmoPlantilla();
    }
}