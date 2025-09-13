package uabc.inc.analisisabstraccion.Twilio;

import uabc.inc.analisisabstraccion.Twilio.TwilioConfigurador;
import uabc.inc.analisisabstraccion.Interfaces.NotificacionFactory;
import uabc.inc.analisisabstraccion.Interfaces.Plantilla;
import uabc.inc.analisisabstraccion.Interfaces.Notificador;
import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class TwilioFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new TwilioNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new TwilioConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new TwilioPlantilla();
    }
}