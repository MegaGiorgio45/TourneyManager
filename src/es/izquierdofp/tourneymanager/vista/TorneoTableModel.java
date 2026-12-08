/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.modelo.Torneo;
import es.izquierdofp.tourneymanager.modelo.Juego;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TorneoTableModel extends AbstractTableModel {

    private String[] columnas = {
        "Nombre", "Juego", "Fecha", "Premio", "Online"
    };

    private List<Torneo> torneos = new ArrayList<>();
    private List<Juego> juegos = new ArrayList<>();

    @Override
    public int getRowCount() {
        return torneos.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int columna) {
        return columnas[columna];
    }

    // para que el premio se ordene como numero y no como texto
    @Override
    public Class<?> getColumnClass(int columna) {
        if (columna == 3) {
            return Double.class;
        }
        return String.class;
    }

    @Override
    public Object getValueAt(int fila, int columna) {

        Torneo torneo = torneos.get(fila);

        switch (columna) {

            case 0:
                return torneo.getNombre();

            case 1:
                for (Juego juego : juegos) {
                    if (juego.getId() == torneo.getJuegoId()) {
                        return juego.getNombre();
                    }
                }
                return "Sin juego";

            case 2:
                return torneo.getFecha();

            case 3:
                return torneo.getPremio();

            case 4:
                return torneo.isOnline() ? "Sí" : "No";

            default:
                return "";
        }
    }

    public void setDatos(List<Torneo> datos) {
        if (datos == null) {
            torneos = new ArrayList<>();
        } else {
            torneos = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    public void setJuegos(List<Juego> datos) {
        if (datos == null) {
            juegos = new ArrayList<>();
        } else {
            juegos = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    public Torneo getTorneoEnFila(int fila) {
        if (fila < 0 || fila >= torneos.size()) {
            return null;
        }

        return torneos.get(fila);
    }
}
