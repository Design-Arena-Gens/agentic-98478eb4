package edu.evaluacion.listadoble;

import javax.swing.JOptionPane;

/**
 * High-level operations over ListaDoble including user input helpers and validations.
 */
public class ManejoListaDoble {
    private final ListaDoble lista = new ListaDoble();

    public ListaDoble getLista() {
        return lista;
    }

    public Elemento solicitarElemento() {
        Integer id = solicitarEntero("Ingrese ID (entero):");
        if (id == null) return null;
        String nombre = solicitarTextoNoVacio("Ingrese nombre:");
        if (nombre == null) return null;
        String desc = solicitarTextoOpcional("Ingrese descripci?n (opcional):");
        return new Elemento(id, nombre, desc);
    }

    public Integer solicitarEntero(String mensaje) {
        while (true) {
            String s = JOptionPane.showInputDialog(null, mensaje, "Entrada", JOptionPane.QUESTION_MESSAGE);
            if (s == null) return null; // cancel
            s = s.trim();
            if (s.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un n?mero.");
                continue;
            }
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Formato inv?lido. Ingrese un n?mero entero v?lido.");
            }
        }
    }

    public String solicitarTextoNoVacio(String mensaje) {
        while (true) {
            String s = JOptionPane.showInputDialog(null, mensaje, "Entrada", JOptionPane.QUESTION_MESSAGE);
            if (s == null) return null; // cancel
            s = s.trim();
            if (!s.isEmpty()) return s;
            JOptionPane.showMessageDialog(null, "El texto no puede estar vac?o.");
        }
    }

    public String solicitarTextoOpcional(String mensaje) {
        String s = JOptionPane.showInputDialog(null, mensaje, "Entrada", JOptionPane.QUESTION_MESSAGE);
        if (s == null) return "";
        return s.trim();
    }

    public void insertarInicio(Elemento e) {
        lista.insertarInicio(e);
    }

    public void insertarFinal(Elemento e) {
        lista.insertarFinal(e);
    }

    public void imprimirDesdeCabeza() {
        if (lista.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La lista est? vac?a.");
            return;
        }
        JOptionPane.showMessageDialog(null, lista.imprimirDesdeCabeza(), "Lista (cabeza->cola)", JOptionPane.INFORMATION_MESSAGE);
    }

    public void imprimirDesdeCola() {
        if (lista.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La lista est? vac?a.");
            return;
        }
        JOptionPane.showMessageDialog(null, lista.imprimirDesdeCola(), "Lista (cola->cabeza)", JOptionPane.INFORMATION_MESSAGE);
    }

    public void buscarPorId() {
        if (lista.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La lista est? vac?a.");
            return;
        }
        Integer id = solicitarEntero("Ingrese ID a buscar:");
        if (id == null) return;
        Object encontrado = lista.buscarPorId(id);
        if (encontrado == null) {
            JOptionPane.showMessageDialog(null, "No se encontr? elemento con ID " + id + ".");
        } else {
            JOptionPane.showMessageDialog(null, "Encontrado: " + encontrado);
        }
    }

    public void insertarAntesDe() {
        if (lista.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La lista est? vac?a.");
            return;
        }
        Integer idRef = solicitarEntero("Insertar ANTES de ID:");
        if (idRef == null) return;
        Elemento e = solicitarElemento();
        if (e == null) return;
        boolean ok = lista.insertarAntesDe(idRef, e);
        JOptionPane.showMessageDialog(null, ok ? "Insertado correctamente." : "No existe el ID de referencia.");
    }

    public void insertarDespuesDe() {
        if (lista.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La lista est? vac?a.");
            return;
        }
        Integer idRef = solicitarEntero("Insertar DESPU?S de ID:");
        if (idRef == null) return;
        Elemento e = solicitarElemento();
        if (e == null) return;
        boolean ok = lista.insertarDespuesDe(idRef, e);
        JOptionPane.showMessageDialog(null, ok ? "Insertado correctamente." : "No existe el ID de referencia.");
    }

    public void eliminarPorId() {
        if (lista.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La lista est? vac?a.");
            return;
        }
        Integer id = solicitarEntero("Eliminar elemento con ID:");
        if (id == null) return;
        boolean ok = lista.eliminarPorId(id);
        JOptionPane.showMessageDialog(null, ok ? "Eliminado correctamente." : "No se encontr? el ID indicado.");
    }

    public void eliminarInicio() {
        if (lista.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La lista est? vac?a.");
            return;
        }
        Object v = lista.eliminarInicio();
        JOptionPane.showMessageDialog(null, "Eliminado al inicio: " + v);
    }

    public void eliminarFinal() {
        if (lista.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La lista est? vac?a.");
            return;
        }
        Object v = lista.eliminarFinal();
        JOptionPane.showMessageDialog(null, "Eliminado al final: " + v);
    }

    public void vaciar() {
        if (lista.estaVacia()) {
            JOptionPane.showMessageDialog(null, "La lista ya est? vac?a.");
            return;
        }
        lista.liberar();
        JOptionPane.showMessageDialog(null, "Lista vaciada correctamente.");
    }

    public void mostrarTamanio() {
        JOptionPane.showMessageDialog(null, "Tama?o de la lista: " + lista.getTamanio());
    }
}
