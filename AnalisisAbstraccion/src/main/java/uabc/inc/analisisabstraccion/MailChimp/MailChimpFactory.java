/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.MailChimp;

import uabc.inc.analisisabstraccion.MailChimp.MailChimpConfigurador;
import uabc.inc.analisisabstraccion.Interfaces.NotificacionFactory;
import uabc.inc.analisisabstraccion.Interfaces.Plantilla;
import uabc.inc.analisisabstraccion.Interfaces.Notificador;
import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class MailChimpFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new MailChimpNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new MailChimpConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new MailChimpPlantilla();
    }
}