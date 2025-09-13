/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.SendGrid;

import uabc.inc.analisisabstraccion.Interfaces.Plantilla;

/**
 *
 * @author alexm
 */
public class SendGridPlantilla implements Plantilla {
    private String estilo;

    @Override
    public String aplicarPlantilla(String mensaje) {
        return "[SendGrid-" + estilo + "] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}


