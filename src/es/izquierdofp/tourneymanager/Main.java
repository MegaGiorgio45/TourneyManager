/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager;

import com.formdev.flatlaf.FlatLightLaf;
import es.izquierdofp.tourneymanager.datos.DatabaseManager;
import es.izquierdofp.tourneymanager.vista.VentanaPrincipal;
import javax.swing.SwingUtilities;

/**
 *
 * @author 2DAM
 */
public class Main {

    public static void main(String[] args) {

        // el tema se pone antes de crear la ventana
        FlatLightLaf.setup();

        DatabaseManager.inicializar();

        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });

    }

}
