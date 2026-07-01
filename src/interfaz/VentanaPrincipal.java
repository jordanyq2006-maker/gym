package interfaz;

import excepciones.ClienteNoEncontradoException;
import excepciones.GimnasioException;
import modelos.Cliente;
import servicios.GimnasioService;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final PanelContenido panelContenido;

    public VentanaPrincipal(GimnasioService servicio, String rol, Cliente clienteLogueado) {
        super("AVANZE GYM");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        panelContenido = new PanelContenido(servicio);
        panelContenido.getPanelCliente().configurarParaRol(rol, clienteLogueado);

        MenuLateral menuLateral = new MenuLateral(e -> {
            String cmd = e.getActionCommand();
            switch (cmd) {
                case MenuLateral.BTN_CLIENTE:
                    panelContenido.mostrarCarta(PanelContenido.CLIENTE);
                    break;
                case MenuLateral.BTN_COACH:
                    panelContenido.mostrarCarta(PanelContenido.COACH);
                    break;
                case MenuLateral.BTN_ADMIN:
                    panelContenido.mostrarCarta(PanelContenido.ADMIN);
                    break;
                case MenuLateral.BTN_SALIR:
                    int opcion = JOptionPane.showConfirmDialog(this, "¿Salir de la aplicación?", "Confirmar salida", JOptionPane.YES_NO_OPTION);
                    if (opcion == JOptionPane.YES_OPTION) {
                        dispose();
                        System.exit(0);
                    }
                    break;
                case MenuLateral.BTN_TEMA:
                    JOptionPane.showMessageDialog(this, "Tema alternativo disponible en preferencias", "Tema", JOptionPane.INFORMATION_MESSAGE);
                    break;
            }
        }, rol);

        add(menuLateral, BorderLayout.WEST);
        add(panelContenido, BorderLayout.CENTER);

        switch (rol) {
            case "ADMIN":
                panelContenido.mostrarCarta(PanelContenido.ADMIN);
                break;
            case "COACH":
                panelContenido.mostrarCarta(PanelContenido.COACH);
                break;
            default:
                panelContenido.mostrarCarta(PanelContenido.CLIENTE);
                break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }

            GimnasioService servicio = new GimnasioService();
            LoginDialog loginDialog = new LoginDialog(null, servicio);
            loginDialog.setVisible(true);

            if (loginDialog.isAutenticado()) {
                String rol = loginDialog.getRol();
                Cliente clienteLogueado = null;
                if ("CLIENTE".equals(rol)) {
                    try {
                        clienteLogueado = servicio.buscarClientePorCedula(loginDialog.getUsuario());
                    } catch (GimnasioException e) {
                        JOptionPane.showMessageDialog(null, "Error al buscar el perfil del cliente: " + e.getMessage(), "Error de Perfil", JOptionPane.ERROR_MESSAGE);
                        System.exit(1);
                        return;
                    }
                }
                VentanaPrincipal vp = new VentanaPrincipal(servicio, rol, clienteLogueado);
                vp.setVisible(true);
            } else {
                System.exit(0);
            }
        });
    }
}