package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import modelo.FrutaModelo;
import vista.FrutaVista;

public class FrutaControlador implements ActionListener {

    private FrutaVista vista;
    private FrutaModelo modelo;
    private DefaultListModel<String> modeloLista; // Necesario para llenar la JList

    public FrutaControlador(FrutaVista vista, FrutaModelo modelo) {
        this.vista = vista;
        this.modelo = modelo;
        this.modeloLista = new DefaultListModel<>();
        
        // 1. Cargar datos iniciales (SET en la Vista)
        cargarDatos();
        
        // 2. Escuchar el botón
        this.vista.getBtnSeleccionar().addActionListener(this);
    }
    
    public void iniciar() {
        vista.setTitle("MVC JList - Ejemplo JDK 17");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    // Método para llenar la lista visualmente
    private void cargarDatos() {
        modeloLista.addElement("Manzana");
        modeloLista.addElement("Pera");
        modeloLista.addElement("Uva");
        modeloLista.addElement("Sandía");
        
        // Asignamos el modelo de datos al componente gráfico JList
        vista.getLstFrutas().setModel(modeloLista);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnSeleccionar()) {
            
            // 1. GET (Obtener dato de la Vista - Entrada)
            String seleccion = vista.getLstFrutas().getSelectedValue();
            
            if (seleccion != null) {
                // 2. SET (Guardar en el Modelo)
                modelo.setFrutaSeleccionada(seleccion);
                
                // 3. GET (Leer del Modelo procesado)
                String datoDelModelo = modelo.getFrutaSeleccionada();
                
                // 4. SET (Mostrar en la Vista - Salida)
                vista.getLblResultado().setText("Seleccionaste: " + datoDelModelo);
            } else {
                JOptionPane.showMessageDialog(vista, "Por favor, selecciona una fruta primero.");
            }
        }
    }
}