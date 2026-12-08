/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author fabri
 */

package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class InscripcionTableModel extends AbstractTableModel {

    private String[] columnas = {
        "Equipo", "Torneo", "Posicion"
    };

    private List<Inscripcion> inscripciones = new ArrayList<>();
    private List<Equipo> equipos = new ArrayList<>();
    private List<Torneo> torneos = new ArrayList<>();

    @Override
    public int getRowCount() {
        return inscripciones.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int columna) {
        return columnas[columna];
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        if (columna == 2) {
            return Integer.class;
        }
        return String.class;
    }

    @Override
    public Object getValueAt(int fila, int columna) {

        Inscripcion inscripcion = inscripciones.get(fila);

        switch (columna) {

            case 0:
                for (Equipo equipo : equipos) {
                    if (equipo.getId() == inscripcion.getEquipoId()) {
                        return equipo.getNombre();
                    }
                }
                return "Equipo no encontrado";

            case 1:
                for (Torneo torneo : torneos) {
                    if (torneo.getId() == inscripcion.getTorneoId()) {
                        return torneo.getNombre();
                    }
                }
                return "Torneo no encontrado";

            case 2:
                // si es null el renderer pone "Sin jugar"
                return inscripcion.getPosicion();

            default:
                return "";
        }
    }

    public void setDatos(List<Inscripcion> datos) {
        if (datos == null) {
            inscripciones = new ArrayList<>();
        } else {
            inscripciones = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    public void setEquipos(List<Equipo> datos) {
        if (datos == null) {
            equipos = new ArrayList<>();
        } else {
            equipos = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    public void setTorneos(List<Torneo> datos) {
        if (datos == null) {
            torneos = new ArrayList<>();
        } else {
            torneos = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    public Inscripcion getInscripcionEnFila(int fila) {
        if (fila < 0 || fila >= inscripciones.size()) {
            return null;
        }

        return inscripciones.get(fila);
    }
}

