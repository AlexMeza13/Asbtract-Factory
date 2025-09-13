/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uabc.inc.analisisabstraccion.MailChimp;

import uabc.inc.analisisabstraccion.Interfaces.Configurador;

/**
 *
 * @author alexm
 */
public class MailChimpConfigurador implements Configurador {
    private String apiKey;
    private String lista;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.lista = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "MailChimp - API Key: " + apiKey + ", Lista: " + lista;
    }
}