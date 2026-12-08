/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.awt.Color;
import java.awt.Component;
import java.time.LocalDate;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author fabri
 */
public class TorneoRenderer extends DefaultTableCellRenderer {

    private Color gris = new Color(150, 150, 150);
    private Color naranja = new Color(230, 126, 34);
    private Color verde = new Color(39, 174, 96);

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        // la fila de la vista no tiene por que ser la del modelo si esta ordenado
        int filaModelo = table.convertRowIndexToModel(row);
        TorneoTableModel modelo = (TorneoTableModel) table.getModel();
        Torneo torneo = modelo.getTorneoEnFila(filaModelo);

        LocalDate fecha = LocalDate.parse(torneo.getFecha());
        LocalDate hoy = LocalDate.now();

        if (!isSelected) {
            if (fecha.isBefore(hoy)) {
                c.setForeground(gris);
            } else if (!fecha.isAfter(hoy.plusDays(7))) {
                c.setForeground(naranja);
            } else {
                c.setForeground(verde);
            }
        }

        return c;
    }
}
