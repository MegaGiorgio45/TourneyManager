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
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class JugadorTableModel extends AbstractTableModel {

    private String[] columnas = {
        "Nick", "Nombre", "Rol", "Edad"
    };

    private List<Jugador> jugadores = new ArrayList<>();
    private List<Rol> roles = new ArrayList<>();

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
                for (Rol rol : roles) {
                    if (rol.getId() == jugador.getRolId()) {
                        return rol.getNombre();
                    }
                }
                return "Sin rol";
            case 3:
                return jugador.getEdad();
            default:
                return "";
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

    public void setRoles(List<Rol> datos) {
        if (datos == null) {
            roles = new ArrayList<>();
        } else {
            roles = new ArrayList<>(datos);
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
