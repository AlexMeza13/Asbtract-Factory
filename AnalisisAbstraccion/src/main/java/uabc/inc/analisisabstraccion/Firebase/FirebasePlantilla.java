/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.Firebase;

import uabc.inc.analisisabstraccion.Interfaces.Plantilla;

/**
 *
 * @author alexm
 */

public class FirebasePlantilla implements Plantilla {
    private String estilo;

    @Override
    public String aplicarPlantilla(String mensaje) {
        return "[Firebase-" + estilo + "] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}