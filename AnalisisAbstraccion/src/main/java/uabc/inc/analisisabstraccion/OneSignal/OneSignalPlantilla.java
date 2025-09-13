/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.OneSignal;

import uabc.inc.analisisabstraccion.Interfaces.Plantilla;

/**
 *
 * @author alexm
 */
public class OneSignalPlantilla implements Plantilla {
    private String estilo;

    @Override
    public String aplicarPlantilla(String mensaje) {
        return "[OneSignal-" + estilo + "] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}