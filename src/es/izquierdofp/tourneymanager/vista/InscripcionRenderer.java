/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author fabri
 */
public class InscripcionRenderer extends DefaultTableCellRenderer {

    private Color oro = new Color(255, 215, 0);
    private Color plata = new Color(192, 192, 192);
    private Color bronce = new Color(205, 127, 50);

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        if (value == null) {
            setText("Sin jugar");
        }

        int filaModelo = table.convertRowIndexToModel(row);
        InscripcionTableModel modelo = (InscripcionTableModel) table.getModel();
        Inscripcion inscripcion = modelo.getInscripcionEnFila(filaModelo);
        Integer posicion = inscripcion.getPosicion();

        if (!isSelected) {
            if (posicion != null && posicion == 1) {
                c.setBackground(oro);
                c.setForeground(Color.BLACK);
            } else if (posicion != null && posicion == 2) {
                c.setBackground(plata);
                c.setForeground(Color.BLACK);
            } else if (posicion != null && posicion == 3) {
                c.setBackground(bronce);
                c.setForeground(Color.BLACK);
            } else {
                c.setBackground(table.getBackground());
                c.setForeground(table.getForeground());
            }
        }

        return c;
    }
}
