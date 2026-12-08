/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import java.awt.Component;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import javax.swing.JFileChooser;
import javax.swing.JTable;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author fabri
 */
public class CsvExporter {

    public static File elegirArchivo(Component padre, String nombre) {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Exportar a CSV");
        selector.setFileFilter(new FileNameExtensionFilter("Archivos CSV", "csv"));
        selector.setSelectedFile(new File(nombre + ".csv"));

        int opcion = selector.showSaveDialog(padre);
        if (opcion != JFileChooser.APPROVE_OPTION) {
            return null;
        }

        File archivo = selector.getSelectedFile();
        // si el usuario no pone la extension se la añadimos
        if (!archivo.getName().toLowerCase().endsWith(".csv")) {
            archivo = new File(archivo.getAbsolutePath() + ".csv");
        }
        return archivo;
    }

    // se exporta lo que se ve en la tabla (con el filtro y el orden que tenga)
    public static void exportar(JTable tabla, File archivo) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(archivo, StandardCharsets.UTF_8));

        String linea = "";
        for (int c = 0; c < tabla.getColumnCount(); c++) {
            linea = linea + tabla.getColumnName(c);
            if (c < tabla.getColumnCount() - 1) {
                linea = linea + ";";
            }
        }
        pw.println(linea);

        for (int f = 0; f < tabla.getRowCount(); f++) {
            linea = "";
            for (int c = 0; c < tabla.getColumnCount(); c++) {
                Object valor = tabla.getValueAt(f, c);
                if (valor != null) {
                    linea = linea + valor;
                }
                if (c < tabla.getColumnCount() - 1) {
                    linea = linea + ";";
                }
            }
            pw.println(linea);
        }

        pw.close();
    }
}
