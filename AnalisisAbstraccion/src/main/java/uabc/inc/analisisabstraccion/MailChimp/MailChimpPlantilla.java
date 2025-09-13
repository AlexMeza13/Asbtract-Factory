/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.MailChimp;

import uabc.inc.analisisabstraccion.Interfaces.Plantilla;

/**
 *
 * @author alexm
 */
public class MailChimpPlantilla implements Plantilla {
    private String estilo;

    @Override
    public String aplicarPlantilla(String mensaje) {
        return "[MailChimp-" + estilo + "] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}