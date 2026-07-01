package interfaz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class MenuLateral extends JPanel {

    public static final String BTN_CLIENTE = "AREA_CLIENTE";
    public static final String BTN_COACH  = "AREA_COACH";
    public static final String BTN_ADMIN  = "AREA_ADMIN";
    public static final String BTN_SALIR  = "SALIR";
    public static final String BTN_TEMA  = "TOGGLE_TEMA";

    private final JButton btnCliente = new JButton("Área Cliente");
    private final JButton btnCoach  = new JButton("Área Coach");
    private final JButton btnAdmin  = new JButton("Área Admin");
    private final JButton btnSalir  = new JButton("Salir");
    private final JButton btnTema  = new JButton("🌙 Modo Claro / Oscuro");

    public MenuLateral(ActionListener listener, String rol) {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(200, 0));

        JPanel botones = new JPanel();
        botones.setLayout(new GridBagLayout());
        botones.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 12, 8, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        btnCliente.setActionCommand(BTN_CLIENTE);
        btnCoach.setActionCommand(BTN_COACH);
        btnAdmin.setActionCommand(BTN_ADMIN);
        btnSalir.setActionCommand(BTN_SALIR);
        btnTema.setActionCommand(BTN_TEMA);

        Color bg = new Color(26, 35, 126);          // Azul profundo moderno
        Color accent = new Color(102, 51, 153);     // Púrpura elegante
        setBackground(bg);
        botones.setBackground(bg);

        styleButton(btnCliente, accent, Color.BLACK);
        styleButton(btnCoach, accent, Color.BLACK);
        styleButton(btnAdmin, accent, Color.BLACK);
        styleButton(btnSalir, new Color(220, 53, 69), Color.WHITE); // Rojo para salir
        styleButton(btnTema, new Color(41, 128, 185), Color.WHITE); // Azul claro para toggle

        // Lógica de visibilidad por rol
        btnAdmin.setVisible("ADMIN".equals(rol));
        btnCoach.setVisible("ADMIN".equals(rol) || "COACH".equals(rol));
        
        int gridY = 0;
        if (btnCliente.isVisible()) {
            gbc.gridy = gridY++;
            botones.add(btnCliente, gbc);
        }
        if (btnCoach.isVisible()) {
            gbc.gridy = gridY++;
            botones.add(btnCoach, gbc);
        }
        if (btnAdmin.isVisible()) {
            gbc.gridy = gridY++;
            botones.add(btnAdmin, gbc);
        }

        // Spacer
        gbc.weighty = 1.0;
        gbc.gridy = gridY++; 
        botones.add(Box.createVerticalGlue(), gbc);

        gbc.weighty = 0.0;
        gbc.gridy = gridY++;
        botones.add(btnSalir, gbc);

        // Tema claro/oscuro
        gbc.gridy = gridY;
        botones.add(btnTema, gbc);

        add(botones, BorderLayout.NORTH);

        // Asignar listener externo
        btnCliente.addActionListener(listener);
        btnCoach.addActionListener(listener);
        btnAdmin.addActionListener(listener);
        btnSalir.addActionListener(listener);
        btnTema.addActionListener(listener);
    }

    private void styleButton(JButton b, Color accent, Color textColor) {
        b.setFocusPainted(false);
        b.setBackground(accent);
        b.setForeground(textColor);
        b.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        b.setFont(b.getFont().deriveFont(Font.BOLD, 14f));
    }
}