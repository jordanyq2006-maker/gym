package interfaz;

import servicios.GimnasioService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginDialog extends JDialog {

    private final JTextField tfUsuario = new JTextField(20);
    private final JPasswordField pfPassword = new JPasswordField(20);
    private boolean autenticado = false;
    private String rol;
    private String usuario;
    private final GimnasioService servicio;

    public LoginDialog(Frame owner, GimnasioService servicio) {
        super(owner, "Inicio de Sesión", true);
        this.servicio = servicio;
        initUI(owner);
    }

    private void initUI(Frame owner) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Usuario (Cédula):"), gbc);

        gbc.gridx = 1;
        panel.add(tfUsuario, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Contraseña:"), gbc);

        gbc.gridx = 1;
        panel.add(pfPassword, gbc);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnLogin = new JButton("Iniciar Sesión");
        JButton btnCancelar = new JButton("Cancelar");

        btnLogin.setBackground(new Color(102, 51, 153));
        btnLogin.setForeground(Color.BLACK);
        btnLogin.setFocusPainted(false);

        botones.add(btnLogin);
        botones.add(btnCancelar);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(botones, gbc);

        btnCancelar.addActionListener(e -> {
            autenticado = false;
            dispose();
        });

        btnLogin.addActionListener((ActionEvent e) -> autenticar());
        getRootPane().setDefaultButton(btnLogin);

        setContentPane(panel);
        pack();
        setResizable(false);
        setLocationRelativeTo(owner);
    }

    private void autenticar() {
        this.usuario = tfUsuario.getText().trim();
        String password = new String(pfPassword.getPassword());

        if (!"monstergym".equals(password)) {
            JOptionPane.showMessageDialog(this, "Contraseña incorrecta.", "Error de Autenticación", JOptionPane.ERROR_MESSAGE);
            pfPassword.setText("");
            return;
        }

        if ("1104952369".equals(this.usuario)) {
            this.rol = "ADMIN";
            this.autenticado = true;
            dispose();
            return;
        }

        boolean esCoach = servicio.obtenerTodosLosCoaches().stream()
                .anyMatch(c -> c.getCedula().equals(this.usuario));
        if (esCoach) {
            this.rol = "COACH";
            this.autenticado = true;
            dispose();
            return;
        }

        boolean esCliente = servicio.obtenerTodosLosClientes().stream()
                .anyMatch(c -> c.getCedula().equals(this.usuario));
        if (esCliente) {
            this.rol = "CLIENTE";
            this.autenticado = true;
            dispose();
            return;
        }

        JOptionPane.showMessageDialog(this, "Usuario con cédula '" + this.usuario + "' no encontrado.", "Error de Autenticación", JOptionPane.ERROR_MESSAGE);
    }

    public boolean isAutenticado() {
        return autenticado;
    }

    public String getRol() {
        return rol;
    }

    public String getUsuario() {
        return usuario;
    }
}