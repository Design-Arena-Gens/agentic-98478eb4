package edu.evaluacion.listadoble;

import javax.swing.JOptionPane;

/**
 * Main class with an interactive menu using JOptionPane dialogs.
 */
public class Main {
    private static final String MENU = String.join("\n",
            "===== MEN? LISTA DOBLE =====",
            "1) Insertar al inicio",
            "2) Insertar al final",
            "3) Imprimir desde cabeza",
            "4) Imprimir desde cola",
            "5) Buscar por ID",
            "6) Insertar ANTES de ID",
            "7) Insertar DESPU?S de ID",
            "8) Eliminar por ID",
            "9) Eliminar al inicio",
            "10) Eliminar al final",
            "11) Vaciar lista",
            "12) Mostrar tama?o",
            "0) Salir"
    );

    public static void main(String[] args) {
        ManejoListaDoble manejo = new ManejoListaDoble();
        while (true) {
            String input = JOptionPane.showInputDialog(null, MENU, "Lista Doble", JOptionPane.QUESTION_MESSAGE);
            if (input == null) {
                // User canceled, confirm exit
                int r = JOptionPane.showConfirmDialog(null, "?Desea salir?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (r == JOptionPane.YES_OPTION) break;
                else continue;
            }
            input = input.trim();
            if (input.isEmpty()) continue;
            int opcion;
            try {
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Opci?n inv?lida.");
                continue;
            }

            switch (opcion) {
                case 1: {
                    Elemento e = manejo.solicitarElemento();
                    if (e != null) {
                        manejo.insertarInicio(e);
                        JOptionPane.showMessageDialog(null, "Insertado al inicio.");
                    }
                    break;
                }
                case 2: {
                    Elemento e = manejo.solicitarElemento();
                    if (e != null) {
                        manejo.insertarFinal(e);
                        JOptionPane.showMessageDialog(null, "Insertado al final.");
                    }
                    break;
                }
                case 3: {
                    manejo.imprimirDesdeCabeza();
                    break;
                }
                case 4: {
                    manejo.imprimirDesdeCola();
                    break;
                }
                case 5: {
                    manejo.buscarPorId();
                    break;
                }
                case 6: {
                    manejo.insertarAntesDe();
                    break;
                }
                case 7: {
                    manejo.insertarDespuesDe();
                    break;
                }
                case 8: {
                    manejo.eliminarPorId();
                    break;
                }
                case 9: {
                    manejo.eliminarInicio();
                    break;
                }
                case 10: {
                    manejo.eliminarFinal();
                    break;
                }
                case 11: {
                    manejo.vaciar();
                    break;
                }
                case 12: {
                    manejo.mostrarTamanio();
                    break;
                }
                case 0: {
                    JOptionPane.showMessageDialog(null, "Saliendo...");
                    System.exit(0);
                    return;
                }
                default: {
                    JOptionPane.showMessageDialog(null, "Opci?n fuera de rango.");
                }
            }
        }
    }
}
