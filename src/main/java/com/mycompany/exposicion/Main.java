
package com.mycompany.exposicion;

import controlador.FrutaControlador;
import modelo.FrutaModelo;
import vista.FrutaVista;

public class Main {
    public static void main(String[] args) {

        FrutaModelo mod = new FrutaModelo();
        FrutaVista vis = new FrutaVista();
        
        FrutaControlador ctrl = new FrutaControlador(vis, mod);
        
        ctrl.iniciar();
    }
}