
package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.modelo.Equipo;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class EquipoTableModel extends AbstractTableModel {

    // Columnas que se mostraran en la tabla
    private String[] columnas = {
        "Nombre", "Ciudad", "Fundacion", "Logo"
    };

    // Lista donde guardamos los equipos
    private List<Equipo> equipos = new ArrayList<>();

    // Devuelve el numero de filas
    @Override
    public int getRowCount() {
        return equipos.size();
    }

    // Devuelve el numero de columnas
    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    // Devuelve el nombre de cada columna
    @Override
    public String getColumnName(int columna) {
        return columnas[columna];
    }

    // Devuelve el valor que se muestra en cada celda
    @Override
    public Object getValueAt(int fila, int columna) {

        Equipo equipo = equipos.get(fila);

        switch (columna) {

            case 0:
                return equipo.getNombre();

            case 1:
                return equipo.getCiudad();

            case 2:
                return equipo.getFundacion();

            case 3:
                if (equipo.getLogo() == null ||
                    equipo.getLogo().isEmpty()) {
                    return "Sin logo";
                } else {
                    return "Con logo";
                }

            default:
                return "";
        }
    }

    // Sustituye la lista de equipos
    public void setDatos(List<Equipo> datos) {

        if (datos == null) {
            equipos = new ArrayList<>();
        } else {
            equipos = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    // Devuelve el equipo de una fila seleccionada
    public Equipo getEquipoEnFila(int fila) {

        if (fila < 0 || fila >= equipos.size()) {
            return null;
        }

        return equipos.get(fila);
    }
}
