/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.OneSignal;

import uabc.inc.analisisabstraccion.OneSignal.OneSignalConfigurador;
import uabc.inc.analisisabstraccion.Interfaces.NotificacionFactory;
import uabc.inc.analisisabstraccion.Interfaces.Plantilla;
import uabc.inc.analisisabstraccion.Interfaces.Notificador;
import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class OneSignalFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new OneSignalNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new OneSignalConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new OneSignalPlantilla();
    }
}