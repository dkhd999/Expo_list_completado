package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.FrutaModelo;
import vista.FrutaVista;

// 1. Declaración de la clase e implementación de la Interfaz
// 'implements ActionListener' es un contrato. Le dice a Java:
// "Esta clase FrutaControlador sabe cómo reaccionar cuando alguien hace clic en un botón".
public class FrutaControlador implements ActionListener {

    // 2. Referencia a la VISTA
    // Declaramos una variable para guardar la ventana. 
    // Necesitamos esto para poder decirle a la vista: "Muestra este mensaje" o "Dame el texto que escribió el usuario".
    private FrutaVista vista;
    
    // 3. Referencia al MODELO
    // Declaramos una variable para guardar la lógica/datos.
    // Necesitamos esto para decirle al modelo: "Guarda esta nueva fruta".
    private FrutaModelo modelo;

    public FrutaControlador(FrutaVista vista, FrutaModelo modelo) {
        // vista (a la derecha del igual): Es el objeto que viene "volando" desde el Main. Es temporal.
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
    
    // 1. Asigna el título de la ventana
    // Establece el texto que aparecerá en la barra superior (barra de título) del marco.
    public void iniciar() {
        vista.setTitle("MVC JList - Ejemplo ");
    // 2. Centra la ventana en la pantalla
    // Al pasarle 'null' como argumento, Java entiende que la ventana no debe posicionarse
    // relativa a otro componente, sino al centro del monitor del usuario
        vista.setLocationRelativeTo(null);
       
     // 3. Hace visible la ventana
    // Por defecto, las ventanas (JFrames) en Java se crean invisibles.
    // Este método es el interruptor que finalmente muestra la interfaz al usuario.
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