package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.FrutaModelo;
import vista.FrutaVista;

public class FrutaControlador implements ActionListener {

    private FrutaVista vista;
    private FrutaModelo modelo;

    public FrutaControlador(FrutaVista vista, FrutaModelo modelo) {
        this.vista = vista;
        this.modelo = modelo;

        // 1. CONEXIÓN MVC:
        // Conectamos la lista visual (JList) con los datos del Modelo.
        // Esto hace que si agregas algo al modelo, aparezca automático en la vista.
        this.vista.listaFrutas.setModel(this.modelo.getModeloLista());
        
        // (Opcional) Agregamos datos de prueba iniciales usando el modelo
        this.modelo.agregarFruta("Manzana");
        this.modelo.agregarFruta("Pera");
        this.modelo.agregarFruta("Uva");

        // 2. ACTIVAR LOS BOTONES (Escuchar clics)
        // OJO: Faltaba agregar el listener al botón de agregar
        this.vista.btnSeleccionar.addActionListener(this);
        this.vista.btnAgregar.addActionListener(this);
    }
    
    public void iniciar() {
        vista.setTitle("MVC JList - Ejemplo ");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        // --- CASO 1: BOTÓN AGREGAR (SET) ---
        if (e.getSource() == vista.btnAgregar) {
            String nuevaFruta = vista.txtEscribir.getText();
            
            if (!nuevaFruta.isEmpty()) {
                // 1. Enviamos el dato al modelo
                modelo.agregarFruta(nuevaFruta);
                
                // 2. Limpiamos el campo visual
                vista.txtEscribir.setText(""); 
                vista.txtEscribir.requestFocus(); // Pone el cursor listo para escribir otro
            }
        }

        // --- CASO 2: BOTÓN VER SELECCIÓN (GET) ---
        if (e.getSource() == vista.btnSeleccionar) {
            // 1. Preguntamos a la vista qué está seleccionado
            String frutaSeleccionada = vista.listaFrutas.getSelectedValue();
            
            // 2. Mostramos resultado
            if (frutaSeleccionada != null) {
                vista.lblResultado.setText("Seleccionaste: " + frutaSeleccionada);
            } else {
                vista.lblResultado.setText("¡Primero selecciona una fruta!");
            }
        }
    }
}