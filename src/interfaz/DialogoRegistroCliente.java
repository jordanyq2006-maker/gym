package interfaz;

import excepciones.GimnasioException;
import excepciones.ValidacionException;
import modelos.Cliente;
import servicios.GimnasioService;
import servicios.Validador;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class DialogoRegistroCliente extends JDialog {

    private final GimnasioService servicio;

    private final JTextField tfCedula = new JTextField(15);
    private final JLabel lblCedulaErr = new JLabel();
    private final JTextField tfNombre = new JTextField(15);
    private final JLabel lblNombreErr = new JLabel();
    private final JTextField tfApellido = new JTextField(15);
    private final JLabel lblApellidoErr = new JLabel();
    private final JTextField tfFechaNacimiento = new JTextField(10);
    private final JLabel lblFechaNacimientoErr = new JLabel();
    private final JComboBox<String> cbSexo = new JComboBox<>(new String[]{"Masculino", "Femenino"});
    private final JTextField tfTelefono = new JTextField(12);
    private final JLabel lblTelefonoErr = new JLabel();
    private final JTextField tfCorreo = new JTextField(20);
    private final JLabel lblCorreoErr = new JLabel();
    private final JTextField tfDireccion = new JTextField(20);
    private final JLabel lblDireccionErr = new JLabel();
    private final JTextField tfPeso = new JTextField(8);
    private final JLabel lblPesoErr = new JLabel();
    private final JTextField tfAltura = new JTextField(8);
    private final JLabel lblAlturaErr = new JLabel();
    private final JComboBox<String> cbMembresia = new JComboBox<>(new String[]{"BASICA", "PREMIUM"});
    private final JTextField tfFechaInicio = new JTextField(10);
    private final JLabel lblFechaInicioErr = new JLabel();
    private final JTextField tfFechaFin = new JTextField(10);
    private final JLabel lblFechaFinErr = new JLabel();
    private final JTextField tfValorPagado = new JTextField(8);

    public DialogoRegistroCliente(Frame owner, GimnasioService servicio) {
        super(owner, "Registrar Cliente", true);
        this.servicio = servicio;
        initUI(owner);
    }

    private void initUI(Frame owner) {
        JPanel content = new JPanel(new GridBagLayout());
        content.setBorder(new EmptyBorder(12, 12, 12, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 2, 6);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;
        addField(content, gbc, row++, "Cédula:", tfCedula, lblCedulaErr);
        addField(content, gbc, row++, "Nombre:", tfNombre, lblNombreErr);
        addField(content, gbc, row++, "Apellido:", tfApellido, lblApellidoErr);
        addField(content, gbc, row++, "Fecha Nacimiento (yyyy-MM-dd):", tfFechaNacimiento, lblFechaNacimientoErr);
        
        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1; gbc.weightx = 0;
        content.add(new JLabel("Sexo:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        content.add(cbSexo, gbc);
        row++;

        addField(content, gbc, row++, "Teléfono:", tfTelefono, lblTelefonoErr);
        addField(content, gbc, row++, "Correo:", tfCorreo, lblCorreoErr);
        addField(content, gbc, row++, "Dirección:", tfDireccion, lblDireccionErr);
        addField(content, gbc, row++, "Peso (kg):", tfPeso, lblPesoErr);
        addField(content, gbc, row++, "Altura (cm):", tfAltura, lblAlturaErr);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1; gbc.weightx = 0;
        content.add(new JLabel("Membresía:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        content.add(cbMembresia, gbc);
        row++;

        addField(content, gbc, row++, "Fecha Inicio (yyyy-MM-dd):", tfFechaInicio, lblFechaInicioErr);
        addField(content, gbc, row++, "Fecha Fin (yyyy-MM-dd):", tfFechaFin, lblFechaFinErr);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1; gbc.weightx = 0;
        content.add(new JLabel("Valor Pagado:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL;
        tfValorPagado.setEditable(false);
        content.add(tfValorPagado, gbc);
        row++;

        cbMembresia.addActionListener(e -> {
            String tipo = (String) cbMembresia.getSelectedItem();
            if ("BASICA".equals(tipo)) {
                tfValorPagado.setText("25.0");
            } else {
                tfValorPagado.setText("35.0");
            }
        });
        cbMembresia.setSelectedIndex(0);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar Cliente");
        JButton btnCancelar = new JButton("Cancelar");
        btnGuardar.setBackground(new Color(102, 51, 153));
        btnGuardar.setForeground(Color.BLACK);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setOpaque(true);
        btnGuardar.setBorderPainted(false);
        btnCancelar.setFocusPainted(false);

        botones.add(btnCancelar);
        botones.add(btnGuardar);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.EAST; gbc.insets = new Insets(12, 6, 6, 6);
        content.add(botones, gbc);

        setContentPane(content);
        pack();
        setResizable(false);
        setLocationRelativeTo(owner);

        btnCancelar.addActionListener((ActionEvent e) -> dispose());

        btnGuardar.addActionListener((ActionEvent e) -> {
            try {
                String cedula = Validador.validarCedula(tfCedula.getText().trim());
                String nombre = Validador.validarNombre(tfNombre.getText().trim(), "Nombre");
                String apellido = Validador.validarNombre(tfApellido.getText().trim(), "Apellido");
                LocalDate fechaNacimiento = Validador.validarFechaNacimiento(tfFechaNacimiento.getText().trim());
                String sexo = (String) cbSexo.getSelectedItem();
                String telefono = Validador.validarTelefono(tfTelefono.getText().trim());
                String correo = Validador.validarCorreo(tfCorreo.getText().trim());
                String direccion = tfDireccion.getText().trim();
                double peso = Validador.validarPeso(tfPeso.getText().trim());
                double altura = Validador.validarAltura(tfAltura.getText().trim());
                Cliente.TipoMembresia tipoMembresia = "PREMIUM".equals(cbMembresia.getSelectedItem()) ? Cliente.TipoMembresia.PREMIUM : Cliente.TipoMembresia.BASICA;
                LocalDate fechaInicio = Validador.validarFecha(tfFechaInicio.getText().trim(), "Fecha de inicio no válida.");
                LocalDate fechaFin = Validador.validarFecha(tfFechaFin.getText().trim(), "Fecha de fin no válida.");
                Validador.validarRangoFechas(fechaInicio, fechaFin);
                double valorPagado = Double.parseDouble(tfValorPagado.getText());

                Cliente c = new Cliente(cedula, nombre, apellido, fechaNacimiento, sexo, telefono, correo, direccion, peso, altura, tipoMembresia, fechaInicio, fechaFin, valorPagado);
                servicio.registrarCliente(c);
                JOptionPane.showMessageDialog(this, "Cliente registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } catch (ValidacionException | GimnasioException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Validación", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        getRootPane().setDefaultButton(btnGuardar);
    }

    private void addField(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent field, JLabel errLabel) {
        errLabel.setForeground(new Color(200, 0, 0));
        errLabel.setFont(errLabel.getFont().deriveFont(Font.PLAIN, 11f));
        errLabel.setText("");

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 1; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.anchor = GridBagConstraints.WEST;
        panel.add(field, gbc);

        gbc.gridx = 1; gbc.gridy = row + 1; gbc.weightx = 1.0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.insets = new Insets(0, 6, 6, 6);
        panel.add(errLabel, gbc);

        gbc.insets = new Insets(6, 6, 2, 6);
    }
}