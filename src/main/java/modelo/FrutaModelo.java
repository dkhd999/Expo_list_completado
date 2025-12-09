package modelo;

import javax.swing.DefaultListModel;

public class FrutaModelo {

    // Lista real donde se guardan los datos
    private DefaultListModel<String> modeloLista;
    
    // constructor
    public FrutaModelo() {
        // Inicializamos el objeto especial de lista.
        // No usamos un ArrayList normal, usamos DefaultListModel porque está
        // diseñado específicamente para trabajar con componentes visuales (JList).
        modeloLista = new DefaultListModel<>();
    }
    // 2. MÉTODO DE LÓGICA DE NEGOCIO
    // Este método es el único punto de acceso para meter datos en la lista.
    public void agregarFruta(String nombreFruta) {
        // Usamos el método .addElement() propio de DefaultListModel.
        // La "magia" aquí es que al agregar el elemento, este objeto avisa 
        // automáticamente a la Vista para que se refresque y muestre la nueva fruta.
        modeloLista.addElement(nombreFruta);
    }

    // ESTE ES EL MÉTODO QUE TE FALTABA Y CAUSA EL ERROR 1
    public DefaultListModel<String> getModeloLista() {
        return modeloLista;
    }
   
    public void eliminarFruta(int indice) {
        if (indice >= 0) {
            modeloLista.remove(indice);
        }
    }
}