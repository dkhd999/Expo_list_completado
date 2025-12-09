
package com.mycompany.exposicion;

import controlador.FrutaControlador;
import modelo.FrutaModelo;
import vista.FrutaVista;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciamos el MODELO
        // Este objeto contendrá los datos y la lógica (ej. calcular precios, guardar nombres).
        FrutaModelo mod = new FrutaModelo();
        
        // 2. Instanciamos la VISTA
        // Este objeto crea la interfaz gráfica (ventanas, botones, inputs), 
        // pero aún no sabe qué hacer cuando se presionan los botones.
        FrutaVista vis = new FrutaVista();
        
        // 3. Instanciamos el CONTROLADOR
        // Este es el paso clave: Le pasamos la Vista y el Modelo al Controlador.
        // Así, el Controlador puede "escuchar" a la vista y "mandar órdenes" al modelo.
        FrutaControlador ctrl = new FrutaControlador(vis, mod);
        
        // 4. Iniciamos la aplicación
        // Este método suele configurar la ventana (título, ubicación) 
        // y finalmente la hace visible al usuario (setVisible(true)).
        ctrl.iniciar();
    }
}