package uabc.inc.analisisabstraccion.Interfaces;

/**
 *
 * @author alexm
 */
// Notificador.java
public interface Notificador {
    void enviar(String destinatario, String mensaje);
    boolean verificarConexion();
}


