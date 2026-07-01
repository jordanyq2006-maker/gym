package interfaz;

import excepciones.GimnasioException;
import modelos.Cliente;
import servicios.GimnasioService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class PanelContenido extends JPanel {

    public static final String CLIENTE = "CLIENTE";
    public static final String COACH = "COACH";
    public static final String ADMIN = "ADMIN";

    private final CardLayout cards;
    private final GimnasioService servicio;
    
    private final PanelCliente panelCliente;
    private JTable tablaClientesAdmin;
    private DefaultTableModel modelAdmin;
    private JLabel valTotal, valPremium, valBasico, valCoaches;
    private JTable tablaClientesCoach;
    private DefaultTableModel modelCoach;

    public PanelContenido(GimnasioService servicio) {
        this.servicio = servicio;
        this.cards = new CardLayout();
        setLayout(cards);

        this.panelCliente = new PanelCliente(servicio);
        add(panelCliente, CLIENTE);
        add(createAdminPanel(), ADMIN);
        add(createCoachPanel(), COACH);
    }

    public void mostrarCarta(String nombre) {
        cards.show(this, nombre);
        if (ADMIN.equals(nombre)) {
            actualizarTablaAdmin(null, "TODAS");
            actualizarEstadisticas();
        } else if (COACH.equals(nombre)) {
            actualizarTablaCoach(null, "TODAS");
        }
    }

    public PanelCliente getPanelCliente() {
        return panelCliente;
    }

    private JPanel createFiltroPanel(DefaultTableModel model, String tipoPanel) {
        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelFiltro.setBackground(Color.WHITE);

        JTextField tfNombreFiltro = new JTextField(15);
        JComboBox<String> cbMembresiaFiltro = new JComboBox<>(new String[]{"TODAS", "BASICA", "PREMIUM"});
        JButton btnFiltrar = new JButton("Filtrar");
        JButton btnLimpiar = new JButton("Limpiar");

        panelFiltro.add(new JLabel("Nombre:"));
        panelFiltro.add(tfNombreFiltro);
        panelFiltro.add(new JLabel("Membresía:"));
        panelFiltro.add(cbMembresiaFiltro);
        panelFiltro.add(btnFiltrar);
        panelFiltro.add(btnLimpiar);

        btnFiltrar.addActionListener(e -> {
            String nombre = tfNombreFiltro.getText().trim();
            String membresia = (String) cbMembresiaFiltro.getSelectedItem();
            if ("ADMIN".equals(tipoPanel)) {
                actualizarTablaAdmin(nombre, membresia);
            } else {
                actualizarTablaCoach(nombre, membresia);
            }
        });

        btnLimpiar.addActionListener(e -> {
            tfNombreFiltro.setText("");
            cbMembresiaFiltro.setSelectedIndex(0);
            if ("ADMIN".equals(tipoPanel)) {
                actualizarTablaAdmin(null, "TODAS");
            } else {
                actualizarTablaCoach(null, "TODAS");
            }
        });

        return panelFiltro;
    }

    private JPanel createAdminPanel() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(16, 16, 16, 16));
        p.setBackground(Color.WHITE);

        JLabel title = new JLabel("Panel de Administración");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        
        String[] cols = {"Cédula", "Nombre", "Membresía", "Vencimiento"};
        modelAdmin = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaClientesAdmin = new JTable(modelAdmin);
        tablaClientesAdmin.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel panelFiltros = createFiltroPanel(modelAdmin, "ADMIN");
        
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.add(panelFiltros, BorderLayout.NORTH);
        panelTabla.add(new JScrollPane(tablaClientesAdmin), BorderLayout.CENTER);

        p.add(title, BorderLayout.NORTH);
        p.add(panelTabla, BorderLayout.CENTER);

        // Paneles de estadísticas y botones
        JPanel panelSur = new JPanel(new BorderLayout());
        valTotal = new JLabel("0", SwingConstants.CENTER);
        valPremium = new JLabel("0", SwingConstants.CENTER);
        valBasico = new JLabel("0", SwingConstants.CENTER);
        valCoaches = new JLabel("0", SwingConstants.CENTER);
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 15));
        statsPanel.add(createStatCard("Total Clientes", valTotal));
        statsPanel.add(createStatCard("Premium", valPremium));
        statsPanel.add(createStatCard("Básicos", valBasico));
        statsPanel.add(createStatCard("Coaches", valCoaches));
        panelSur.add(statsPanel, BorderLayout.NORTH);

        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnRegistrar = new JButton("Registrar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        botonesPanel.add(btnRegistrar);
        botonesPanel.add(btnEditar);
        botonesPanel.add(btnEliminar);
        panelSur.add(botonesPanel, BorderLayout.CENTER);
        
        p.add(panelSur, BorderLayout.SOUTH);

        // Action Listeners para botones de admin
        btnRegistrar.addActionListener(e -> {
            new DialogoRegistroCliente((Frame) SwingUtilities.getWindowAncestor(this), servicio).setVisible(true);
            actualizarTablaAdmin(null, "TODAS");
            actualizarEstadisticas();
        });
        btnEditar.addActionListener(e -> {
            int fila = tablaClientesAdmin.getSelectedRow();
            if (fila != -1) {
                String cedula = (String) modelAdmin.getValueAt(fila, 0);
                try {
                    Cliente c = servicio.buscarClientePorCedula(cedula);
                    new DialogoEditarCliente((Frame) SwingUtilities.getWindowAncestor(this), servicio, c).setVisible(true);
                    actualizarTablaAdmin(null, "TODAS");
                    actualizarEstadisticas();
                } catch (GimnasioException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnEliminar.addActionListener(e -> {
             int fila = tablaClientesAdmin.getSelectedRow();
            if (fila != -1) {
                String cedula = (String) modelAdmin.getValueAt(fila, 0);
                int r = JOptionPane.showConfirmDialog(this, "¿Eliminar cliente " + cedula + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (r == JOptionPane.YES_OPTION) {
                    try {
                        servicio.eliminarCliente(cedula);
                        actualizarTablaAdmin(null, "TODAS");
                        actualizarEstadisticas();
                    } catch (GimnasioException ex) {
                        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });

        return p;
    }

    private JPanel createCoachPanel() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(new EmptyBorder(16, 16, 16, 16));
        p.setBackground(Color.WHITE);

        JLabel title = new JLabel("Panel de Coach");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        
        String[] cols = {"Cédula", "Nombre", "Membresía", "Objetivo"};
        modelCoach = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaClientesCoach = new JTable(modelCoach);
        tablaClientesCoach.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel panelFiltros = createFiltroPanel(modelCoach, "COACH");

        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.add(panelFiltros, BorderLayout.NORTH);
        panelTabla.add(new JScrollPane(tablaClientesCoach), BorderLayout.CENTER);
        
        p.add(title, BorderLayout.NORTH);
        p.add(panelTabla, BorderLayout.CENTER);
        
        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnVerCliente = new JButton("Ver Detalles");
        JButton btnGestionarRutinas = new JButton("Gestionar Rutinas");
        botonesPanel.add(btnVerCliente);
        botonesPanel.add(btnGestionarRutinas);
        p.add(botonesPanel, BorderLayout.SOUTH);

        btnVerCliente.addActionListener(e -> {
            int fila = tablaClientesCoach.getSelectedRow();
            if (fila != -1) {
                String cedula = (String) modelCoach.getValueAt(fila, 0);
                try {
                    Cliente c = servicio.buscarClientePorCedula(cedula);
                    JTextArea info = new JTextArea(panelCliente.generarInfoPerfil(c));
                    info.setEditable(false);
                    JOptionPane.showMessageDialog(this, new JScrollPane(info), "Detalles de " + c.getNombre(), JOptionPane.INFORMATION_MESSAGE);
                } catch (GimnasioException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
        
        btnGestionarRutinas.addActionListener(e -> 
            new DialogoGestionRutinas((Frame) SwingUtilities.getWindowAncestor(this), servicio).setVisible(true)
        );

        return p;
    }

    private void actualizarTablaAdmin(String nombre, String membresia) {
        if (modelAdmin == null) return;
        modelAdmin.setRowCount(0);
        List<Cliente> clientes = servicio.obtenerTodosLosClientes().stream()
            .filter(c -> nombre == null || nombre.isBlank() || c.getNombreCompleto().toLowerCase().contains(nombre.toLowerCase()))
            .filter(c -> membresia.equals("TODAS") || c.getMembresia().name().equalsIgnoreCase(membresia))
            .collect(Collectors.toList());
        
        for (Cliente c : clientes) {
            modelAdmin.addRow(new Object[]{
                    c.getCedula(),
                    c.getNombreCompleto(),
                    c.getMembresia().name(),
                    c.getFechaVencimiento() != null ? c.getFechaVencimiento().toString() : "N/A"
            });
        }
    }

    private void actualizarTablaCoach(String nombre, String membresia) {
        if (modelCoach == null) return;
        modelCoach.setRowCount(0);
        List<Cliente> clientes = servicio.obtenerTodosLosClientes().stream()
            .filter(c -> nombre == null || nombre.isBlank() || c.getNombreCompleto().toLowerCase().contains(nombre.toLowerCase()))
            .filter(c -> membresia.equals("TODAS") || c.getMembresia().name().equalsIgnoreCase(membresia))
            .collect(Collectors.toList());

        for (Cliente c : clientes) {
            modelCoach.addRow(new Object[]{
                    c.getCedula(),
                    c.getNombreCompleto(),
                    c.getMembresia().name(),
                    c.getObjetivo()
            });
        }
    }

    private void actualizarEstadisticas() {
        if (valTotal == null) return;
        List<Cliente> clientes = servicio.obtenerTodosLosClientes();
        long premiumCount = clientes.stream().filter(Cliente::esPremium).count();
        valTotal.setText(String.valueOf(clientes.size()));
        valPremium.setText(String.valueOf(premiumCount));
        valBasico.setText(String.valueOf(clientes.size() - premiumCount));
        valCoaches.setText(String.valueOf(servicio.obtenerTodosLosCoaches().size()));
    }

    private JPanel createStatCard(String titulo, JLabel valorLabel) {
        JPanel c = new JPanel(new BorderLayout());
        c.setBackground(new Color(245, 245, 245));
        c.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(8, 8, 8, 8))
        );
        JLabel t = new JLabel(titulo, SwingConstants.CENTER);
        t.setFont(t.getFont().deriveFont(Font.PLAIN, 12f));
        valorLabel.setFont(valorLabel.getFont().deriveFont(Font.BOLD, 18f));
        c.add(t, BorderLayout.NORTH);
        c.add(valorLabel, BorderLayout.CENTER);
        return c;
    }
}