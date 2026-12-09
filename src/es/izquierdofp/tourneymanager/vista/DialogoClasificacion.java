/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.EstadisticasDAO;
import es.izquierdofp.tourneymanager.datos.InscripcionDAO;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.awt.Color;
import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author fabri
 */
public class DialogoClasificacion extends javax.swing.JDialog {

    private InscripcionDAO inscripcionDAO = new InscripcionDAO();
    private EstadisticasDAO estadisticasDAO = new EstadisticasDAO();

    private List<Torneo> torneos = new ArrayList<>();
    private List<Equipo> equipos = new ArrayList<>();

    private DefaultTableModel modeloClasificacion = new DefaultTableModel(new Object[]{"Puesto", "Equipo"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private DefaultTableModel modeloRanking = new DefaultTableModel(new Object[]{"Puesto", "Equipo", "Puntos"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    // pinta de oro, plata y bronce los tres primeros mirando la columna del puesto
    private DefaultTableCellRenderer colorPodio = new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            Object puesto = table.getValueAt(row, 0);

            if (!isSelected) {
                if (puesto.equals(1)) {
                    c.setBackground(new Color(255, 215, 0));
                    c.setForeground(Color.BLACK);
                } else if (puesto.equals(2)) {
                    c.setBackground(new Color(192, 192, 192));
                    c.setForeground(Color.BLACK);
                } else if (puesto.equals(3)) {
                    c.setBackground(new Color(205, 127, 50));
                    c.setForeground(Color.BLACK);
                } else {
                    c.setBackground(table.getBackground());
                    c.setForeground(table.getForeground());
                }
            }
            return c;
        }
    };

    /**
     * Creates new form DialogoClasificacion
     */
    public DialogoClasificacion(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        tablaClasificacion.setDefaultRenderer(Object.class, colorPodio);
        tablaRanking.setDefaultRenderer(Object.class, colorPodio);
        cargarRanking();
        setSize(520, 420);
        setLocationRelativeTo(parent);
    }

    public void setDatos(List<Torneo> listaTorneos, List<Equipo> listaEquipos) {
        torneos = listaTorneos;
        equipos = listaEquipos;
        cbTorneo.removeAllItems();
        for (Torneo t : torneos) {
            cbTorneo.addItem(t.getNombre());
        }
    }

    public void seleccionarTorneo(int torneoId) {
        for (int i = 0; i < torneos.size(); i++) {
            if (torneos.get(i).getId() == torneoId) {
                cbTorneo.setSelectedIndex(i);
            }
        }
    }

    private void cargarClasificacion() {
        modeloClasificacion.setRowCount(0);

        int pos = cbTorneo.getSelectedIndex();
        if (pos == -1) {
            return;
        }

        Torneo torneo = torneos.get(pos);
        List<Inscripcion> lista = inscripcionDAO.listarPorTorneo(torneo.getId());

        for (Inscripcion i : lista) {
            String nombreEquipo = "";
            for (Equipo e : equipos) {
                if (e.getId() == i.getEquipoId()) {
                    nombreEquipo = e.getNombre();
                }
            }

            if (i.getPosicion() == null) {
                modeloClasificacion.addRow(new Object[]{"Sin jugar", nombreEquipo});
            } else {
                modeloClasificacion.addRow(new Object[]{i.getPosicion(), nombreEquipo});
            }
        }
    }

    private void cargarRanking() {
        modeloRanking.setRowCount(0);
        Map<String, Integer> ranking = estadisticasDAO.ranking();

        int puesto = 1;
        for (String equipo : ranking.keySet()) {
            modeloRanking.addRow(new Object[]{puesto, equipo, ranking.get(equipo)});
            puesto++;
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pestanas = new javax.swing.JTabbedPane();
        panelClasificacion = new javax.swing.JPanel();
        panelTorneo = new javax.swing.JPanel();
        lblTorneo = new javax.swing.JLabel();
        cbTorneo = new javax.swing.JComboBox<>();
        scrollClasificacion = new javax.swing.JScrollPane();
        tablaClasificacion = new javax.swing.JTable();
        panelRanking = new javax.swing.JPanel();
        lblPuntos = new javax.swing.JLabel();
        scrollRanking = new javax.swing.JScrollPane();
        tablaRanking = new javax.swing.JTable();
        panelCerrar = new javax.swing.JPanel();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Clasificación");

        panelClasificacion.setLayout(new java.awt.BorderLayout());

        panelTorneo.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblTorneo.setText("Torneo:");
        panelTorneo.add(lblTorneo);

        cbTorneo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbTorneoActionPerformed(evt);
            }
        });
        panelTorneo.add(cbTorneo);

        panelClasificacion.add(panelTorneo, java.awt.BorderLayout.NORTH);

        tablaClasificacion.setModel(modeloClasificacion);
        scrollClasificacion.setViewportView(tablaClasificacion);

        panelClasificacion.add(scrollClasificacion, java.awt.BorderLayout.CENTER);

        pestanas.addTab("Clasificación del torneo", panelClasificacion);

        panelRanking.setLayout(new java.awt.BorderLayout());

        lblPuntos.setText("Puntos: 1º = 10, 2º = 6, 3º = 4, resto de posiciones = 1");
        lblPuntos.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panelRanking.add(lblPuntos, java.awt.BorderLayout.NORTH);

        tablaRanking.setModel(modeloRanking);
        scrollRanking.setViewportView(tablaRanking);

        panelRanking.add(scrollRanking, java.awt.BorderLayout.CENTER);

        pestanas.addTab("Ranking global", panelRanking);

        getContentPane().add(pestanas, java.awt.BorderLayout.CENTER);

        panelCerrar.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });
        panelCerrar.add(btnCerrar);

        getContentPane().add(panelCerrar, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbTorneoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTorneoActionPerformed
        cargarClasificacion();
    }//GEN-LAST:event_cbTorneoActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JComboBox<String> cbTorneo;
    private javax.swing.JLabel lblPuntos;
    private javax.swing.JLabel lblTorneo;
    private javax.swing.JPanel panelCerrar;
    private javax.swing.JPanel panelClasificacion;
    private javax.swing.JPanel panelRanking;
    private javax.swing.JPanel panelTorneo;
    private javax.swing.JTabbedPane pestanas;
    private javax.swing.JScrollPane scrollClasificacion;
    private javax.swing.JScrollPane scrollRanking;
    private javax.swing.JTable tablaClasificacion;
    private javax.swing.JTable tablaRanking;
    // End of variables declaration//GEN-END:variables
}
