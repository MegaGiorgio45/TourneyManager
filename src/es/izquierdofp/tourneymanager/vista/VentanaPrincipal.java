/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;
import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.datos.EstadisticasDAO;
import es.izquierdofp.tourneymanager.datos.InscripcionDAO;
import es.izquierdofp.tourneymanager.datos.JuegoDAO;
import es.izquierdofp.tourneymanager.datos.JugadorDAO;
import es.izquierdofp.tourneymanager.datos.RolDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import es.izquierdofp.tourneymanager.modelo.Juego;
import es.izquierdofp.tourneymanager.modelo.Jugador;
import es.izquierdofp.tourneymanager.modelo.Rol;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.io.File;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.Timer;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author fabri
 */
public class VentanaPrincipal extends javax.swing.JFrame {

    private EquipoDAO equipoDAO = new EquipoDAO();
    private JugadorDAO jugadorDAO = new JugadorDAO();
    private TorneoDAO torneoDAO = new TorneoDAO();
    private InscripcionDAO inscripcionDAO = new InscripcionDAO();
    private JuegoDAO juegoDAO = new JuegoDAO();
    private RolDAO rolDAO = new RolDAO();
    private EstadisticasDAO estadisticasDAO = new EstadisticasDAO();

    // los modelos se crean antes de initComponents porque las tablas los usan
    private EquipoTableModel modeloEquipos = new EquipoTableModel();
    private JugadorTableModel modeloJugadores = new JugadorTableModel();
    private TorneoTableModel modeloTorneos = new TorneoTableModel();
    private InscripcionTableModel modeloInscripciones = new InscripcionTableModel();

    private TableRowSorter<EquipoTableModel> ordenEquipos;
    private TableRowSorter<TorneoTableModel> ordenTorneos;
    private TableRowSorter<InscripcionTableModel> ordenInscripciones;

    private List<Equipo> equipos;
    private List<Torneo> torneos;
    private List<Juego> juegos;
    private List<Rol> roles;

    private Timer reloj;

    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal() {
        initComponents();

        ordenEquipos = new TableRowSorter<>(modeloEquipos);
        tablaEquipos.setRowSorter(ordenEquipos);
        ordenTorneos = new TableRowSorter<>(modeloTorneos);
        tablaTorneos.setRowSorter(ordenTorneos);
        ordenInscripciones = new TableRowSorter<>(modeloInscripciones);
        tablaInscripciones.setRowSorter(ordenInscripciones);
        tablaJugadores.setAutoCreateRowSorter(true);

        tablaTorneos.setDefaultRenderer(String.class, new TorneoRenderer());
        tablaTorneos.setDefaultRenderer(Double.class, new TorneoRenderer());
        tablaInscripciones.setDefaultRenderer(String.class, new InscripcionRenderer());
        tablaInscripciones.setDefaultRenderer(Integer.class, new InscripcionRenderer());

        // maestro-detalle: al cambiar el equipo seleccionado se cargan sus jugadores
        tablaEquipos.getSelectionModel().addListSelectionListener(e -> cargarJugadores());

        cargarDatos();

        reloj = new Timer(1000, e -> actualizarHora());
        reloj.start();
        actualizarHora();

        setSize(950, 620);
        setLocationRelativeTo(null);
    }

    private void cargarDatos() {
        juegos = juegoDAO.listar();
        roles = rolDAO.listar();
        equipos = equipoDAO.listar();
        torneos = torneoDAO.listar();

        modeloEquipos.setDatos(equipos);
        modeloJugadores.setRoles(roles);
        modeloTorneos.setJuegos(juegos);
        modeloTorneos.setDatos(torneos);
        modeloInscripciones.setEquipos(equipos);
        modeloInscripciones.setTorneos(torneos);
        modeloInscripciones.setDatos(inscripcionDAO.listar());

        cargarJugadores();
        actualizarEstado();
    }

    private void cargarJugadores() {
        Equipo equipo = equipoSeleccionado();
        if (equipo == null) {
            modeloJugadores.setDatos(null);
            lblJugadores.setText("Jugadores (selecciona un equipo)");
        } else {
            modeloJugadores.setDatos(jugadorDAO.listarPorEquipo(equipo.getId()));
            lblJugadores.setText("Jugadores de " + equipo.getNombre());
        }
    }

    private void actualizarEstado() {
        lblTotales.setText("Equipos: " + equipoDAO.contar() + "   Jugadores: " + jugadorDAO.contar()
                + "   Torneos: " + torneoDAO.contar() + "   Inscripciones: " + inscripcionDAO.contar());
        lblPremio.setText("Premios en juego: " + estadisticasDAO.premioTotal() + " €");
    }

    private void actualizarHora() {
        lblHora.setText("Hora: " + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
    }

    private Equipo equipoSeleccionado() {
        int fila = tablaEquipos.getSelectedRow();
        if (fila == -1) {
            return null;
        }
        return modeloEquipos.getEquipoEnFila(tablaEquipos.convertRowIndexToModel(fila));
    }

    private Jugador jugadorSeleccionado() {
        int fila = tablaJugadores.getSelectedRow();
        if (fila == -1) {
            return null;
        }
        return modeloJugadores.getJugadorEnFila(tablaJugadores.convertRowIndexToModel(fila));
    }

    private Torneo torneoSeleccionado() {
        int fila = tablaTorneos.getSelectedRow();
        if (fila == -1) {
            return null;
        }
        return modeloTorneos.getTorneoEnFila(tablaTorneos.convertRowIndexToModel(fila));
    }

    private Inscripcion inscripcionSeleccionada() {
        int fila = tablaInscripciones.getSelectedRow();
        if (fila == -1) {
            return null;
        }
        return modeloInscripciones.getInscripcionEnFila(tablaInscripciones.convertRowIndexToModel(fila));
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void nuevoEquipo() {
        DialogoEquipo dialogo = new DialogoEquipo(this, true);
        dialogo.setVisible(true);

        if (dialogo.isGuardado()) {
            int id = equipoDAO.insertar(dialogo.getEquipo());
            if (id == -1) {
                mostrarError("No se ha podido guardar el equipo. Puede que ya exista un equipo con ese nombre.");
            } else {
                cargarDatos();
                lblMensaje.setText("Equipo añadido");
            }
        }
    }

    private void editarEquipo() {
        Equipo equipo = equipoSeleccionado();
        if (equipo == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un equipo");
            return;
        }

        DialogoEquipo dialogo = new DialogoEquipo(this, true);
        dialogo.setEquipo(equipo);
        dialogo.setVisible(true);

        if (dialogo.isGuardado()) {
            if (equipoDAO.actualizar(dialogo.getEquipo())) {
                cargarDatos();
                lblMensaje.setText("Equipo modificado");
            } else {
                mostrarError("No se ha podido modificar el equipo. Puede que ya exista un equipo con ese nombre.");
            }
        }
    }

    private void eliminarEquipo() {
        Equipo equipo = equipoSeleccionado();
        if (equipo == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un equipo");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres eliminar " + equipo.getNombre()
                + "?\nTambién se borrarán sus jugadores y sus inscripciones.", "Eliminar equipo", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (equipoDAO.eliminar(equipo.getId())) {
                cargarDatos();
                lblMensaje.setText("Equipo eliminado");
            } else {
                mostrarError("No se ha podido eliminar el equipo");
            }
        }
    }

    private void anadirJugador() {
        Equipo equipo = equipoSeleccionado();
        if (equipo == null) {
            JOptionPane.showMessageDialog(this, "Selecciona primero un equipo");
            return;
        }
        if (modeloJugadores.getRowCount() >= 7) {
            mostrarError("Un equipo no puede tener más de 7 jugadores");
            return;
        }

        DialogoJugador dialogo = new DialogoJugador(this, true);
        dialogo.setRoles(roles);
        dialogo.setEquipo(equipo);
        dialogo.setVisible(true);

        if (dialogo.isGuardado()) {
            if (jugadorDAO.insertar(dialogo.getJugador()) == -1) {
                mostrarError("No se ha podido guardar el jugador. Puede que ya exista un jugador con ese nick.");
            } else {
                cargarJugadores();
                actualizarEstado();
                lblMensaje.setText("Jugador añadido");
            }
        }
    }

    private void editarJugador() {
        Equipo equipo = equipoSeleccionado();
        Jugador jugador = jugadorSeleccionado();
        if (jugador == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un jugador");
            return;
        }

        DialogoJugador dialogo = new DialogoJugador(this, true);
        dialogo.setRoles(roles);
        dialogo.setEquipo(equipo);
        dialogo.setJugador(jugador);
        dialogo.setVisible(true);

        if (dialogo.isGuardado()) {
            if (jugadorDAO.actualizar(dialogo.getJugador())) {
                cargarJugadores();
                lblMensaje.setText("Jugador modificado");
            } else {
                mostrarError("No se ha podido modificar el jugador. Puede que ya exista un jugador con ese nick.");
            }
        }
    }

    private void quitarJugador() {
        Jugador jugador = jugadorSeleccionado();
        if (jugador == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un jugador");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this, "¿Quitar a " + jugador.getNick() + " del equipo?",
                "Quitar jugador", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (jugadorDAO.eliminar(jugador.getId())) {
                cargarJugadores();
                actualizarEstado();
                lblMensaje.setText("Jugador eliminado");
            } else {
                mostrarError("No se ha podido quitar el jugador");
            }
        }
    }

    private void nuevoTorneo() {
        DialogoTorneo dialogo = new DialogoTorneo(this, true);
        dialogo.setJuegos(juegos);
        dialogo.setVisible(true);

        if (dialogo.isGuardado()) {
            if (torneoDAO.insertar(dialogo.getTorneo()) == -1) {
                mostrarError("No se ha podido guardar el torneo");
            } else {
                cargarDatos();
                lblMensaje.setText("Torneo añadido");
            }
        }
    }

    private void editarTorneo() {
        Torneo torneo = torneoSeleccionado();
        if (torneo == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un torneo");
            return;
        }

        DialogoTorneo dialogo = new DialogoTorneo(this, true);
        dialogo.setJuegos(juegos);
        dialogo.setTorneo(torneo);
        dialogo.setVisible(true);

        if (dialogo.isGuardado()) {
            if (torneoDAO.actualizar(dialogo.getTorneo())) {
                cargarDatos();
                lblMensaje.setText("Torneo modificado");
            } else {
                mostrarError("No se ha podido modificar el torneo");
            }
        }
    }

    private void eliminarTorneo() {
        Torneo torneo = torneoSeleccionado();
        if (torneo == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un torneo");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres eliminar " + torneo.getNombre()
                + "?\nTambién se borrarán sus inscripciones.", "Eliminar torneo", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (torneoDAO.eliminar(torneo.getId())) {
                cargarDatos();
                lblMensaje.setText("Torneo eliminado");
            } else {
                mostrarError("No se ha podido eliminar el torneo");
            }
        }
    }

    private void nuevaInscripcion() {
        DialogoInscripcion dialogo = new DialogoInscripcion(this, true);
        dialogo.setDatos(equipos, torneos);
        dialogo.setVisible(true);

        if (dialogo.isGuardado()) {
            Inscripcion inscripcion = dialogo.getInscripcion();
            if (estadisticasDAO.equiposInscritos(inscripcion.getTorneoId()) >= 16) {
                mostrarError("Ese torneo ya tiene 16 equipos inscritos");
                return;
            }
            if (inscripcionDAO.insertar(inscripcion) == -1) {
                mostrarError("No se ha podido guardar la inscripción.\nPuede que el equipo ya esté inscrito en ese torneo o que la posición ya esté ocupada.");
            } else {
                cargarDatos();
                lblMensaje.setText("Inscripción añadida");
            }
        }
    }

    private void editarInscripcion() {
        Inscripcion actual = inscripcionSeleccionada();
        if (actual == null) {
            JOptionPane.showMessageDialog(this, "Selecciona una inscripción");
            return;
        }

        DialogoInscripcion dialogo = new DialogoInscripcion(this, true);
        dialogo.setDatos(equipos, torneos);
        dialogo.setInscripcion(actual);
        dialogo.setVisible(true);

        if (dialogo.isGuardado()) {
            Inscripcion inscripcion = dialogo.getInscripcion();
            // si se cambia de torneo hay que mirar que el nuevo no este lleno
            if (inscripcion.getTorneoId() != actual.getTorneoId()
                    && estadisticasDAO.equiposInscritos(inscripcion.getTorneoId()) >= 16) {
                mostrarError("Ese torneo ya tiene 16 equipos inscritos");
                return;
            }
            if (inscripcionDAO.actualizar(inscripcion)) {
                cargarDatos();
                lblMensaje.setText("Inscripción modificada");
            } else {
                mostrarError("No se ha podido modificar la inscripción.\nPuede que la posición ya esté ocupada o que el equipo ya esté inscrito en ese torneo.");
            }
        }
    }

    private void eliminarInscripcion() {
        Inscripcion inscripcion = inscripcionSeleccionada();
        if (inscripcion == null) {
            JOptionPane.showMessageDialog(this, "Selecciona una inscripción");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this, "¿Seguro que quieres eliminar esta inscripción?",
                "Eliminar inscripción", JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            if (inscripcionDAO.eliminar(inscripcion.getId())) {
                cargarDatos();
                lblMensaje.setText("Inscripción eliminada");
            } else {
                mostrarError("No se ha podido eliminar la inscripción");
            }
        }
    }

    private void abrirClasificacion() {
        DialogoClasificacion dialogo = new DialogoClasificacion(this, true);
        dialogo.setDatos(torneos, equipos);
        Inscripcion inscripcion = inscripcionSeleccionada();
        if (inscripcion != null) {
            dialogo.seleccionarTorneo(inscripcion.getTorneoId());
        }
        dialogo.setVisible(true);
    }

    private void exportarCsv() {
        JTable tabla;
        String nombre;
        if (pestanas.getSelectedIndex() == 0) {
            tabla = tablaEquipos;
            nombre = "equipos";
        } else if (pestanas.getSelectedIndex() == 1) {
            tabla = tablaTorneos;
            nombre = "torneos";
        } else {
            tabla = tablaInscripciones;
            nombre = "inscripciones";
        }

        File archivo = CsvExporter.elegirArchivo(this, nombre);
        if (archivo == null) {
            return;
        }

        lblMensaje.setText("Exportando...");

        // el fichero se escribe en segundo plano para no bloquear la ventana
        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                CsvExporter.exportar(tabla, archivo);
                return null;
            }

            @Override
            protected void done() {
                try {
                    get();
                    lblMensaje.setText("Exportado a " + archivo.getName());
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "Datos exportados en " + archivo.getAbsolutePath());
                } catch (Exception e) {
                    lblMensaje.setText("Error al exportar");
                    mostrarError("No se ha podido exportar: " + e.getMessage());
                }
            }
        };
        worker.execute();
    }

    private void cambiarTema(boolean oscuro) {
        if (oscuro) {
            FlatDarkLaf.setup();
        } else {
            FlatLightLaf.setup();
        }
        SwingUtilities.updateComponentTreeUI(this);
        // el menu contextual no esta dentro de la ventana y hay que actualizarlo aparte
        SwingUtilities.updateComponentTreeUI(popupTabla);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        popupTabla = new javax.swing.JPopupMenu();
        itemPopupEditar = new javax.swing.JMenuItem();
        itemPopupEliminar = new javax.swing.JMenuItem();
        pestanas = new javax.swing.JTabbedPane();
        panelEquipos = new javax.swing.JPanel();
        panelBarraEquipos = new javax.swing.JPanel();
        lblBuscarEquipo = new javax.swing.JLabel();
        txtBuscarEquipo = new javax.swing.JTextField();
        btnNuevoEquipo = new javax.swing.JButton();
        btnEditarEquipo = new javax.swing.JButton();
        btnEliminarEquipo = new javax.swing.JButton();
        splitEquipos = new javax.swing.JSplitPane();
        scrollEquipos = new javax.swing.JScrollPane();
        tablaEquipos = new javax.swing.JTable();
        panelJugadores = new javax.swing.JPanel();
        panelBarraJugadores = new javax.swing.JPanel();
        lblJugadores = new javax.swing.JLabel();
        btnAnadirJugador = new javax.swing.JButton();
        btnEditarJugador = new javax.swing.JButton();
        btnQuitarJugador = new javax.swing.JButton();
        scrollJugadores = new javax.swing.JScrollPane();
        tablaJugadores = new javax.swing.JTable();
        panelTorneos = new javax.swing.JPanel();
        panelBarraTorneos = new javax.swing.JPanel();
        lblBuscarTorneo = new javax.swing.JLabel();
        txtBuscarTorneo = new javax.swing.JTextField();
        btnNuevoTorneo = new javax.swing.JButton();
        btnEditarTorneo = new javax.swing.JButton();
        btnEliminarTorneo = new javax.swing.JButton();
        scrollTorneos = new javax.swing.JScrollPane();
        tablaTorneos = new javax.swing.JTable();
        lblLeyenda = new javax.swing.JLabel();
        panelInscripciones = new javax.swing.JPanel();
        panelBarraInscripciones = new javax.swing.JPanel();
        lblBuscarInscripcion = new javax.swing.JLabel();
        txtBuscarInscripcion = new javax.swing.JTextField();
        btnNuevaInscripcion = new javax.swing.JButton();
        btnEditarInscripcion = new javax.swing.JButton();
        btnEliminarInscripcion = new javax.swing.JButton();
        btnClasificacion = new javax.swing.JButton();
        scrollInscripciones = new javax.swing.JScrollPane();
        tablaInscripciones = new javax.swing.JTable();
        panelEstado = new javax.swing.JPanel();
        lblTotales = new javax.swing.JLabel();
        lblPremio = new javax.swing.JLabel();
        lblHora = new javax.swing.JLabel();
        lblMensaje = new javax.swing.JLabel();
        barraMenu = new javax.swing.JMenuBar();
        menuArchivo = new javax.swing.JMenu();
        itemExportar = new javax.swing.JMenuItem();
        sepArchivo = new javax.swing.JPopupMenu.Separator();
        itemSalir = new javax.swing.JMenuItem();
        menuEdicion = new javax.swing.JMenu();
        itemNuevo = new javax.swing.JMenuItem();
        itemEditar = new javax.swing.JMenuItem();
        itemEliminar = new javax.swing.JMenuItem();
        sepEdicion = new javax.swing.JPopupMenu.Separator();
        itemCatalogos = new javax.swing.JMenuItem();
        menuVer = new javax.swing.JMenu();
        itemClasificacion = new javax.swing.JMenuItem();
        sepVer = new javax.swing.JPopupMenu.Separator();
        itemTemaClaro = new javax.swing.JMenuItem();
        itemTemaOscuro = new javax.swing.JMenuItem();
        menuAyuda = new javax.swing.JMenu();
        itemAcercaDe = new javax.swing.JMenuItem();

        itemPopupEditar.setText("Editar");
        itemPopupEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemPopupEditarActionPerformed(evt);
            }
        });
        popupTabla.add(itemPopupEditar);

        itemPopupEliminar.setText("Eliminar");
        itemPopupEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemPopupEliminarActionPerformed(evt);
            }
        });
        popupTabla.add(itemPopupEliminar);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("TourneyManager");

        panelEquipos.setLayout(new java.awt.BorderLayout());

        panelBarraEquipos.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblBuscarEquipo.setText("Buscar:");
        panelBarraEquipos.add(lblBuscarEquipo);

        txtBuscarEquipo.setColumns(20);
        txtBuscarEquipo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarEquipoKeyReleased(evt);
            }
        });
        panelBarraEquipos.add(txtBuscarEquipo);

        btnNuevoEquipo.setText("Nuevo");
        btnNuevoEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoEquipoActionPerformed(evt);
            }
        });
        panelBarraEquipos.add(btnNuevoEquipo);

        btnEditarEquipo.setText("Editar");
        btnEditarEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarEquipoActionPerformed(evt);
            }
        });
        panelBarraEquipos.add(btnEditarEquipo);

        btnEliminarEquipo.setText("Eliminar");
        btnEliminarEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEquipoActionPerformed(evt);
            }
        });
        panelBarraEquipos.add(btnEliminarEquipo);

        panelEquipos.add(panelBarraEquipos, java.awt.BorderLayout.NORTH);

        splitEquipos.setOrientation(javax.swing.JSplitPane.VERTICAL_SPLIT);
        splitEquipos.setResizeWeight(0.6);

        tablaEquipos.setModel(modeloEquipos);
        tablaEquipos.setComponentPopupMenu(popupTabla);
        tablaEquipos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollEquipos.setViewportView(tablaEquipos);

        splitEquipos.setTopComponent(scrollEquipos);

        panelJugadores.setLayout(new java.awt.BorderLayout());

        panelBarraJugadores.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblJugadores.setText("Jugadores (selecciona un equipo)");
        panelBarraJugadores.add(lblJugadores);

        btnAnadirJugador.setText("Añadir");
        btnAnadirJugador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnadirJugadorActionPerformed(evt);
            }
        });
        panelBarraJugadores.add(btnAnadirJugador);

        btnEditarJugador.setText("Editar");
        btnEditarJugador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarJugadorActionPerformed(evt);
            }
        });
        panelBarraJugadores.add(btnEditarJugador);

        btnQuitarJugador.setText("Quitar");
        btnQuitarJugador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarJugadorActionPerformed(evt);
            }
        });
        panelBarraJugadores.add(btnQuitarJugador);

        panelJugadores.add(panelBarraJugadores, java.awt.BorderLayout.NORTH);

        tablaJugadores.setModel(modeloJugadores);
        tablaJugadores.setComponentPopupMenu(popupTabla);
        tablaJugadores.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollJugadores.setViewportView(tablaJugadores);

        panelJugadores.add(scrollJugadores, java.awt.BorderLayout.CENTER);

        splitEquipos.setBottomComponent(panelJugadores);

        panelEquipos.add(splitEquipos, java.awt.BorderLayout.CENTER);

        pestanas.addTab("Equipos", panelEquipos);

        panelTorneos.setLayout(new java.awt.BorderLayout());

        panelBarraTorneos.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblBuscarTorneo.setText("Buscar:");
        panelBarraTorneos.add(lblBuscarTorneo);

        txtBuscarTorneo.setColumns(20);
        txtBuscarTorneo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarTorneoKeyReleased(evt);
            }
        });
        panelBarraTorneos.add(txtBuscarTorneo);

        btnNuevoTorneo.setText("Nuevo");
        btnNuevoTorneo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoTorneoActionPerformed(evt);
            }
        });
        panelBarraTorneos.add(btnNuevoTorneo);

        btnEditarTorneo.setText("Editar");
        btnEditarTorneo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarTorneoActionPerformed(evt);
            }
        });
        panelBarraTorneos.add(btnEditarTorneo);

        btnEliminarTorneo.setText("Eliminar");
        btnEliminarTorneo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarTorneoActionPerformed(evt);
            }
        });
        panelBarraTorneos.add(btnEliminarTorneo);

        panelTorneos.add(panelBarraTorneos, java.awt.BorderLayout.NORTH);

        tablaTorneos.setModel(modeloTorneos);
        tablaTorneos.setComponentPopupMenu(popupTabla);
        tablaTorneos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollTorneos.setViewportView(tablaTorneos);

        panelTorneos.add(scrollTorneos, java.awt.BorderLayout.CENTER);

        lblLeyenda.setText("Gris: ya jugado    Naranja: en los próximos 7 días    Verde: más adelante");
        lblLeyenda.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        panelTorneos.add(lblLeyenda, java.awt.BorderLayout.SOUTH);

        pestanas.addTab("Torneos", panelTorneos);

        panelInscripciones.setLayout(new java.awt.BorderLayout());

        panelBarraInscripciones.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblBuscarInscripcion.setText("Buscar:");
        panelBarraInscripciones.add(lblBuscarInscripcion);

        txtBuscarInscripcion.setColumns(15);
        txtBuscarInscripcion.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarInscripcionKeyReleased(evt);
            }
        });
        panelBarraInscripciones.add(txtBuscarInscripcion);

        btnNuevaInscripcion.setText("Nueva inscripción");
        btnNuevaInscripcion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevaInscripcionActionPerformed(evt);
            }
        });
        panelBarraInscripciones.add(btnNuevaInscripcion);

        btnEditarInscripcion.setText("Editar");
        btnEditarInscripcion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarInscripcionActionPerformed(evt);
            }
        });
        panelBarraInscripciones.add(btnEditarInscripcion);

        btnEliminarInscripcion.setText("Eliminar");
        btnEliminarInscripcion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarInscripcionActionPerformed(evt);
            }
        });
        panelBarraInscripciones.add(btnEliminarInscripcion);

        btnClasificacion.setText("Clasificación");
        btnClasificacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClasificacionActionPerformed(evt);
            }
        });
        panelBarraInscripciones.add(btnClasificacion);

        panelInscripciones.add(panelBarraInscripciones, java.awt.BorderLayout.NORTH);

        tablaInscripciones.setModel(modeloInscripciones);
        tablaInscripciones.setComponentPopupMenu(popupTabla);
        tablaInscripciones.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollInscripciones.setViewportView(tablaInscripciones);

        panelInscripciones.add(scrollInscripciones, java.awt.BorderLayout.CENTER);

        pestanas.addTab("Inscripciones", panelInscripciones);

        getContentPane().add(pestanas, java.awt.BorderLayout.CENTER);

        panelEstado.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 20, 5));

        lblTotales.setText("Equipos: 0");
        panelEstado.add(lblTotales);

        lblPremio.setText("Premios: 0 €");
        panelEstado.add(lblPremio);

        lblHora.setText("00:00:00");
        panelEstado.add(lblHora);

        lblMensaje.setText(" ");
        panelEstado.add(lblMensaje);

        getContentPane().add(panelEstado, java.awt.BorderLayout.SOUTH);

        menuArchivo.setText("Archivo");

        itemExportar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_S, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemExportar.setText("Exportar a CSV...");
        itemExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemExportarActionPerformed(evt);
            }
        });
        menuArchivo.add(itemExportar);
        menuArchivo.add(sepArchivo);

        itemSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemSalir.setText("Salir");
        itemSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemSalirActionPerformed(evt);
            }
        });
        menuArchivo.add(itemSalir);

        barraMenu.add(menuArchivo);

        menuEdicion.setText("Edición");

        itemNuevo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemNuevo.setText("Nuevo");
        itemNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemNuevoActionPerformed(evt);
            }
        });
        menuEdicion.add(itemNuevo);

        itemEditar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemEditar.setText("Editar");
        itemEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemEditarActionPerformed(evt);
            }
        });
        menuEdicion.add(itemEditar);

        itemEliminar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0));
        itemEliminar.setText("Eliminar");
        itemEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemEliminarActionPerformed(evt);
            }
        });
        menuEdicion.add(itemEliminar);
        menuEdicion.add(sepEdicion);

        itemCatalogos.setText("Juegos y roles...");
        itemCatalogos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemCatalogosActionPerformed(evt);
            }
        });
        menuEdicion.add(itemCatalogos);

        barraMenu.add(menuEdicion);

        menuVer.setText("Ver");

        itemClasificacion.setText("Clasificación y ranking");
        itemClasificacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemClasificacionActionPerformed(evt);
            }
        });
        menuVer.add(itemClasificacion);
        menuVer.add(sepVer);

        itemTemaClaro.setText("Tema claro");
        itemTemaClaro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemTemaClaroActionPerformed(evt);
            }
        });
        menuVer.add(itemTemaClaro);

        itemTemaOscuro.setText("Tema oscuro");
        itemTemaOscuro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemTemaOscuroActionPerformed(evt);
            }
        });
        menuVer.add(itemTemaOscuro);

        barraMenu.add(menuVer);

        menuAyuda.setText("Ayuda");

        itemAcercaDe.setText("Acerca de");
        itemAcercaDe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itemAcercaDeActionPerformed(evt);
            }
        });
        menuAyuda.add(itemAcercaDe);

        barraMenu.add(menuAyuda);

        setJMenuBar(barraMenu);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtBuscarEquipoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarEquipoKeyReleased
        // (?i) es para que no distinga mayusculas de minusculas
        ordenEquipos.setRowFilter(RowFilter.regexFilter("(?i)" + txtBuscarEquipo.getText()));
    }//GEN-LAST:event_txtBuscarEquipoKeyReleased

    private void btnNuevoEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoEquipoActionPerformed
        nuevoEquipo();
    }//GEN-LAST:event_btnNuevoEquipoActionPerformed

    private void btnEditarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarEquipoActionPerformed
        editarEquipo();
    }//GEN-LAST:event_btnEditarEquipoActionPerformed

    private void btnEliminarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEquipoActionPerformed
        eliminarEquipo();
    }//GEN-LAST:event_btnEliminarEquipoActionPerformed

    private void btnAnadirJugadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnadirJugadorActionPerformed
        anadirJugador();
    }//GEN-LAST:event_btnAnadirJugadorActionPerformed

    private void btnEditarJugadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarJugadorActionPerformed
        editarJugador();
    }//GEN-LAST:event_btnEditarJugadorActionPerformed

    private void btnQuitarJugadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarJugadorActionPerformed
        quitarJugador();
    }//GEN-LAST:event_btnQuitarJugadorActionPerformed

    private void txtBuscarTorneoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarTorneoKeyReleased
        ordenTorneos.setRowFilter(RowFilter.regexFilter("(?i)" + txtBuscarTorneo.getText()));
    }//GEN-LAST:event_txtBuscarTorneoKeyReleased

    private void btnNuevoTorneoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoTorneoActionPerformed
        nuevoTorneo();
    }//GEN-LAST:event_btnNuevoTorneoActionPerformed

    private void btnEditarTorneoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarTorneoActionPerformed
        editarTorneo();
    }//GEN-LAST:event_btnEditarTorneoActionPerformed

    private void btnEliminarTorneoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarTorneoActionPerformed
        eliminarTorneo();
    }//GEN-LAST:event_btnEliminarTorneoActionPerformed

    private void txtBuscarInscripcionKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarInscripcionKeyReleased
        ordenInscripciones.setRowFilter(RowFilter.regexFilter("(?i)" + txtBuscarInscripcion.getText()));
    }//GEN-LAST:event_txtBuscarInscripcionKeyReleased

    private void btnNuevaInscripcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevaInscripcionActionPerformed
        nuevaInscripcion();
    }//GEN-LAST:event_btnNuevaInscripcionActionPerformed

    private void btnEditarInscripcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarInscripcionActionPerformed
        editarInscripcion();
    }//GEN-LAST:event_btnEditarInscripcionActionPerformed

    private void btnEliminarInscripcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarInscripcionActionPerformed
        eliminarInscripcion();
    }//GEN-LAST:event_btnEliminarInscripcionActionPerformed

    private void btnClasificacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClasificacionActionPerformed
        abrirClasificacion();
    }//GEN-LAST:event_btnClasificacionActionPerformed

    private void itemExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemExportarActionPerformed
        exportarCsv();
    }//GEN-LAST:event_itemExportarActionPerformed

    private void itemSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_itemSalirActionPerformed

    private void itemNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemNuevoActionPerformed
        if (pestanas.getSelectedIndex() == 0) {
            nuevoEquipo();
        } else if (pestanas.getSelectedIndex() == 1) {
            nuevoTorneo();
        } else {
            nuevaInscripcion();
        }
    }//GEN-LAST:event_itemNuevoActionPerformed

    private void itemEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemEditarActionPerformed
        if (pestanas.getSelectedIndex() == 0) {
            editarEquipo();
        } else if (pestanas.getSelectedIndex() == 1) {
            editarTorneo();
        } else {
            editarInscripcion();
        }
    }//GEN-LAST:event_itemEditarActionPerformed

    private void itemEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemEliminarActionPerformed
        if (pestanas.getSelectedIndex() == 0) {
            eliminarEquipo();
        } else if (pestanas.getSelectedIndex() == 1) {
            eliminarTorneo();
        } else {
            eliminarInscripcion();
        }
    }//GEN-LAST:event_itemEliminarActionPerformed

    private void itemPopupEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemPopupEditarActionPerformed
        // el mismo menu sirve para todas las tablas, miramos desde cual se ha abierto
        if (popupTabla.getInvoker() == tablaJugadores) {
            editarJugador();
        } else {
            itemEditarActionPerformed(evt);
        }
    }//GEN-LAST:event_itemPopupEditarActionPerformed

    private void itemPopupEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemPopupEliminarActionPerformed
        if (popupTabla.getInvoker() == tablaJugadores) {
            quitarJugador();
        } else {
            itemEliminarActionPerformed(evt);
        }
    }//GEN-LAST:event_itemPopupEliminarActionPerformed

    private void itemCatalogosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCatalogosActionPerformed
        DialogoCatalogos dialogo = new DialogoCatalogos(this, true);
        dialogo.setVisible(true);
        // por si se ha renombrado algun juego o rol
        cargarDatos();
    }//GEN-LAST:event_itemCatalogosActionPerformed

    private void itemClasificacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemClasificacionActionPerformed
        abrirClasificacion();
    }//GEN-LAST:event_itemClasificacionActionPerformed

    private void itemTemaClaroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemTemaClaroActionPerformed
        cambiarTema(false);
    }//GEN-LAST:event_itemTemaClaroActionPerformed

    private void itemTemaOscuroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemTemaOscuroActionPerformed
        cambiarTema(true);
    }//GEN-LAST:event_itemTemaOscuroActionPerformed

    private void itemAcercaDeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemAcercaDeActionPerformed
        JOptionPane.showMessageDialog(this, "TourneyManager 1.0\nGestor de equipos y torneos de eSports\n\n"
                + "Jorge López Val y Fabricio Cáceres\n2º DAM - Desarrollo de Interfaces",
                "Acerca de", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_itemAcercaDeActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton btnAnadirJugador;
    private javax.swing.JButton btnClasificacion;
    private javax.swing.JButton btnEditarEquipo;
    private javax.swing.JButton btnEditarInscripcion;
    private javax.swing.JButton btnEditarJugador;
    private javax.swing.JButton btnEditarTorneo;
    private javax.swing.JButton btnEliminarEquipo;
    private javax.swing.JButton btnEliminarInscripcion;
    private javax.swing.JButton btnEliminarTorneo;
    private javax.swing.JButton btnNuevaInscripcion;
    private javax.swing.JButton btnNuevoEquipo;
    private javax.swing.JButton btnNuevoTorneo;
    private javax.swing.JButton btnQuitarJugador;
    private javax.swing.JMenuItem itemAcercaDe;
    private javax.swing.JMenuItem itemCatalogos;
    private javax.swing.JMenuItem itemClasificacion;
    private javax.swing.JMenuItem itemEditar;
    private javax.swing.JMenuItem itemEliminar;
    private javax.swing.JMenuItem itemExportar;
    private javax.swing.JMenuItem itemNuevo;
    private javax.swing.JMenuItem itemPopupEditar;
    private javax.swing.JMenuItem itemPopupEliminar;
    private javax.swing.JMenuItem itemSalir;
    private javax.swing.JMenuItem itemTemaClaro;
    private javax.swing.JMenuItem itemTemaOscuro;
    private javax.swing.JLabel lblBuscarEquipo;
    private javax.swing.JLabel lblBuscarInscripcion;
    private javax.swing.JLabel lblBuscarTorneo;
    private javax.swing.JLabel lblHora;
    private javax.swing.JLabel lblJugadores;
    private javax.swing.JLabel lblLeyenda;
    private javax.swing.JLabel lblMensaje;
    private javax.swing.JLabel lblPremio;
    private javax.swing.JLabel lblTotales;
    private javax.swing.JMenu menuArchivo;
    private javax.swing.JMenu menuAyuda;
    private javax.swing.JMenu menuEdicion;
    private javax.swing.JMenu menuVer;
    private javax.swing.JPanel panelBarraEquipos;
    private javax.swing.JPanel panelBarraInscripciones;
    private javax.swing.JPanel panelBarraJugadores;
    private javax.swing.JPanel panelBarraTorneos;
    private javax.swing.JPanel panelEquipos;
    private javax.swing.JPanel panelEstado;
    private javax.swing.JPanel panelInscripciones;
    private javax.swing.JPanel panelJugadores;
    private javax.swing.JPanel panelTorneos;
    private javax.swing.JTabbedPane pestanas;
    private javax.swing.JPopupMenu popupTabla;
    private javax.swing.JScrollPane scrollEquipos;
    private javax.swing.JScrollPane scrollInscripciones;
    private javax.swing.JScrollPane scrollJugadores;
    private javax.swing.JScrollPane scrollTorneos;
    private javax.swing.JPopupMenu.Separator sepArchivo;
    private javax.swing.JPopupMenu.Separator sepEdicion;
    private javax.swing.JPopupMenu.Separator sepVer;
    private javax.swing.JSplitPane splitEquipos;
    private javax.swing.JTable tablaEquipos;
    private javax.swing.JTable tablaInscripciones;
    private javax.swing.JTable tablaJugadores;
    private javax.swing.JTable tablaTorneos;
    private javax.swing.JTextField txtBuscarEquipo;
    private javax.swing.JTextField txtBuscarInscripcion;
    private javax.swing.JTextField txtBuscarTorneo;
    // End of variables declaration//GEN-END:variables
}
