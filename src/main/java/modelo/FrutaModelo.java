package modelo;

import javax.swing.DefaultListModel;

public class FrutaModelo {

    // Lista real donde se guardan los datos
    private DefaultListModel<String> modeloLista;

    public FrutaModelo() {
        modeloLista = new DefaultListModel<>();
    }

    public void agregarFruta(String nombreFruta) {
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