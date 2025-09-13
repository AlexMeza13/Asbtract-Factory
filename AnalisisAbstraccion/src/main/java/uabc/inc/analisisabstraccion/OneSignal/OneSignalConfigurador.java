/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.OneSignal;

import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class OneSignalConfigurador implements Configurador {
    private String appId;
    private String apiKey;

    @Override
    public void configurar(String[] parametros) {
        this.appId = parametros[0];
        this.apiKey = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "OneSignal - AppID: " + appId + ", API Key: " + apiKey;
    }
}