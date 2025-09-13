/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.Firebase;

import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class FirebaseConfigurador implements Configurador {
    private String apiKey;
    private String proyecto;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.proyecto = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Firebase - API Key: " + apiKey + ", Proyecto: " + proyecto;
    }
}