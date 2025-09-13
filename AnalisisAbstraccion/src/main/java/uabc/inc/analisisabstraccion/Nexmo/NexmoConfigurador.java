/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.Nexmo;

import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class NexmoConfigurador implements Configurador {
    private String apiKey;
    private String apiSecret;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.apiSecret = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Nexmo - API Key: " + apiKey + ", Secret: " + apiSecret;
    }
}