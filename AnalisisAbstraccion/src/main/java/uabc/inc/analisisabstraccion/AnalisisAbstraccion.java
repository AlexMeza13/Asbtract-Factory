package uabc.inc.analisisabstraccion;

import uabc.inc.analisisabstraccion.Twilio.TwilioFactory;
import uabc.inc.analisisabstraccion.SendGrid.SendGridFactory;
import uabc.inc.analisisabstraccion.OneSignal.OneSignalFactory;
import uabc.inc.analisisabstraccion.Nexmo.NexmoFactory;
import uabc.inc.analisisabstraccion.MailChimp.MailChimpFactory;
import uabc.inc.analisisabstraccion.Firebase.FirebaseFactory;
import uabc.inc.analisisabstraccion.Interfaces.NotificacionFactory;

/**
 *
 * @author alexm
 */
public class AnalisisAbstraccion {

     public static void main(String[] args) {

        System.out.println("\n EMAIL: SendGrid ");
        ejecutarPrueba("email", "sendgrid", new String[]{"SG-123456", "miempresa.com"},"cliente1@email.com");

        System.out.println("\n EMAIL: MailChimp ");
        ejecutarPrueba("email", "mailchimp",new String[]{"MC-abcdef", "lista-clientes"},"cliente2@email.com");

        System.out.println("\n SMS: Twilio ");
        ejecutarPrueba("sms", "twilio",new String[]{"AC-987654", "+14151234567"},"+521551111111");

        System.out.println("\n SMS: Nexmo ");
        ejecutarPrueba("sms", "nexmo",new String[]{"NX-12345", "secretXYZ"},"+521552222222");

        System.out.println("\n PUSH: Firebase ");
        ejecutarPrueba("push", "firebase",new String[]{"firebase-api-key", "mi-proyecto"},"tokenFirebase123");;

        System.out.println("\n PUSH: OneSignal ");
        ejecutarPrueba("push", "onesignal",new String[]{"OS-app-id", "OS-rest-key"},"tokenOneSignal456");
    }

    private static void ejecutarPrueba(String plataforma, String proveedor, String[] config, String destinatario) {
        NotificacionFactory factory = obtenerFactory(plataforma, proveedor);
        SistemaNotificaciones sistema = new SistemaNotificaciones(factory);
        sistema.inicializar();
        sistema.configurarSistema(config);
        sistema.probarPlantilla("Mensaje de prueba");
        sistema.enviarNotificacion(destinatario, "Notificacion de prueba con " + proveedor);
    }

    private static NotificacionFactory obtenerFactory(String plataforma, String proveedor) {
        switch (plataforma + "-" + proveedor) {
            case "email-sendgrid":
                return new SendGridFactory();
            case "email-mailchimp":
                return new MailChimpFactory();
            case "sms-twilio":
                return new TwilioFactory();
            case "sms-nexmo":
                return new NexmoFactory();
            case "push-firebase":
                return new FirebaseFactory();
            case "push-onesignal":
                return new OneSignalFactory();
            default:
                throw new IllegalArgumentException("Combinación no soportada");
        }
    }
}
