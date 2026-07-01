package interfaz;

import modelos.Ejercicio;
import modelos.Rutina;
import servicios.GimnasioService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Arrays;

public class DialogoGestionRutinas extends JDialog {

    private final GimnasioService servicio;
    private JComboBox<String> cbGrupoMuscular;
    private JTextField tfEjercicio, tfSeries, tfRepeticiones, tfPeso, tfDescanso, tfDia;
    private JTextArea taRutina;

    public DialogoGestionRutinas(Frame owner, GimnasioService servicio) {
        super(owner, "Gestión de Rutinas", true);
        this.servicio = servicio;
        initUI(owner);
    }

    private void initUI(Frame owner) {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(mainPanel);

        // Panel de creación de ejercicios
        JPanel panelCreacion = new JPanel(new GridBagLayout());
        panelCreacion.setBorder(BorderFactory.createTitledBorder("Crear Ejercicio"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] grupos = {"Pecho", "Espalda", "Hombros", "Bíceps", "Tríceps", "Pierna", "Glúteos", "Abdomen", "Cardio"};
        cbGrupoMuscular = new JComboBox<>(grupos);
        tfEjercicio = new JTextField(15);
        tfSeries = new JTextField(5);
        tfRepeticiones = new JTextField(5);
        tfPeso = new JTextField(5);
        tfDescanso = new JTextField(5);
        tfDia = new JTextField(10);

        gbc.gridx = 0; gbc.gridy = 0; panelCreacion.add(new JLabel("Grupo Muscular:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; panelCreacion.add(cbGrupoMuscular, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panelCreacion.add(new JLabel("Ejercicio:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; panelCreacion.add(tfEjercicio, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panelCreacion.add(new JLabel("Series:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; panelCreacion.add(tfSeries, gbc);
        gbc.gridx = 0; gbc.gridy = 3; panelCreacion.add(new JLabel("Repeticiones:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; panelCreacion.add(tfRepeticiones, gbc);
        gbc.gridx = 2; gbc.gridy = 0; panelCreacion.add(new JLabel("Peso (kg):"), gbc);
        gbc.gridx = 3; gbc.gridy = 0; panelCreacion.add(tfPeso, gbc);
        gbc.gridx = 2; gbc.gridy = 1; panelCreacion.add(new JLabel("Descanso (s):"), gbc);
        gbc.gridx = 3; gbc.gridy = 1; panelCreacion.add(tfDescanso, gbc);
        gbc.gridx = 2; gbc.gridy = 2; panelCreacion.add(new JLabel("Día:"), gbc);
        gbc.gridx = 3; gbc.gridy = 2; panelCreacion.add(tfDia, gbc);

        JButton btnAgregar = new JButton("Agregar Ejercicio a la Rutina");
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 4; gbc.anchor = GridBagConstraints.CENTER;
        panelCreacion.add(btnAgregar, gbc);

        // Área de texto para la rutina
        taRutina = new JTextArea(15, 40);
        taRutina.setEditable(false);
        taRutina.setBorder(BorderFactory.createTitledBorder("Rutina Actual"));

        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar y Asignar Rutina");
        JButton btnCerrar = new JButton("Cerrar");
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCerrar);

        add(panelCreacion, BorderLayout.NORTH);
        add(new JScrollPane(taRutina), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregarEjercicio());
        btnCerrar.addActionListener(e -> dispose());
        btnGuardar.addActionListener(e -> guardarRutina());

        pack();
        setLocationRelativeTo(owner);
    }

    private void agregarEjercicio() {
        String grupo = (String) cbGrupoMuscular.getSelectedItem();
        String nombre = tfEjercicio.getText();
        String series = tfSeries.getText();
        String repeticiones = tfRepeticiones.getText();
        String peso = tfPeso.getText();
        String descanso = tfDescanso.getText();
        String dia = tfDia.getText();

        if (nombre.isBlank() || series.isBlank() || repeticiones.isBlank() || peso.isBlank() || descanso.isBlank() || dia.isBlank()) {
            JOptionPane.showMessageDialog(this, "Todos los campos del ejercicio son obligatorios.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String linea = String.format("Día: %s, Grupo: %s, Ejercicio: %s, Series: %s, Reps: %s, Peso: %s kg, Descanso: %s s\n",
                dia, grupo, nombre, series, repeticiones, peso, descanso);
        taRutina.append(linea);

        // Limpiar campos
        tfEjercicio.setText("");
        tfSeries.setText("");
        tfRepeticiones.setText("");
        tfPeso.setText("");
        tfDescanso.setText("");
    }

    private void guardarRutina() {
        // Lógica para guardar la rutina y asignarla a un cliente
        JOptionPane.showMessageDialog(this, "Funcionalidad de guardar y asignar rutina pendiente.", "Pendiente", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}