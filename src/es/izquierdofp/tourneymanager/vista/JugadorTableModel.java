/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package es.izquierdofp.tourneymanager.vista;
/**
 *
 * @author fabri
 */



import es.izquierdofp.tourneymanager.modelo.Jugador;
import es.izquierdofp.tourneymanager.modelo.Rol;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

public class JugadorTableModel extends AbstractTableModel {

    private List<Jugador> jugadores = new ArrayList<>();
    private Map<Integer, String> nombresRoles = new HashMap<>();

    private final String[] columnas = {
        "Nick", "Nombre", "Rol", "Edad"
    };

    @Override
    public int getRowCount() {
        return jugadores.size();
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
    public Object getValueAt(int fila, int columna) {
        Jugador jugador = jugadores.get(fila);

        switch (columna) {
            case 0:
                return jugador.getNick();
            case 1:
                return jugador.getNombre();
            case 2:
                return nombresRoles.getOrDefault(jugador.getRolId(), "Sin rol");
            case 3:
                return jugador.getEdad();
            default:
                return null;
        }
    }

    public void setDatos(List<Jugador> datos) {
        if (datos == null) {
            jugadores = new ArrayList<>();
        } else {
            jugadores = new ArrayList<>(datos);
        }

        fireTableDataChanged();
    }

    public void setRoles(List<Rol> roles) {
        nombresRoles.clear();

        if (roles != null) {
            for (Rol rol : roles) {
                nombresRoles.put(rol.getId(), rol.getNombre());
            }
        }

        fireTableDataChanged();
    }

    public Jugador getJugadorEnFila(int fila) {
        if (fila < 0 || fila >= jugadores.size()) {
            return null;
        }

        return jugadores.get(fila);
    }
}
