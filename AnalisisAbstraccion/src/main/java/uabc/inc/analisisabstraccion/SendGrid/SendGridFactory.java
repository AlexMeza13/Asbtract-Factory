/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.SendGrid;

import uabc.inc.analisisabstraccion.SendGrid.SendGridConfigurador;
import uabc.inc.analisisabstraccion.Interfaces.NotificacionFactory;
import uabc.inc.analisisabstraccion.Interfaces.Plantilla;
import uabc.inc.analisisabstraccion.Interfaces.Notificador;
import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class SendGridFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new SendGridNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new SendGridConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new SendGridPlantilla();
    }
}
