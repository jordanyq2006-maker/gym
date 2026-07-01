package interfaz;

import excepciones.GimnasioException;
import excepciones.ValidacionException;
import modelos.Cliente;
import modelos.Ejercicio;
import modelos.Rutina;
import servicios.GimnasioService;
import servicios.Validador;

import javax.swing.*;
import java.awt.*;

public class PanelCliente extends JPanel {

    private final GimnasioService servicio;
    private Cliente clienteLogueado;
    private String rol;

    private final JButton btnRegistrar = new JButton("Registrar Cliente");
    private final JButton btnVerPerfil = new JButton("Ver Perfil");
    private final JButton btnVerRutina = new JButton("Ver Rutina");
    private final JButton btnActualizarPeso = new JButton("Actualizar Peso");
    private final JButton btnCanjear = new JButton("Canjear Beneficio");

    public PanelCliente(GimnasioService servicio) {
        this.servicio = servicio;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("Área Cliente");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        botones.setBackground(new Color(245, 247, 250));

        btnRegistrar.addActionListener(e -> {
            DialogoRegistroCliente dialog = new DialogoRegistroCliente((Frame) SwingUtilities.getWindowAncestor(this), servicio);
            dialog.setVisible(true);
        });
        btnVerPerfil.addActionListener(e -> abrirDialogoVerPerfil());
        btnVerRutina.addActionListener(e -> abrirDialogoVerRutina());
        btnActualizarPeso.addActionListener(e -> abrirDialogoActualizarPeso());
        btnCanjear.addActionListener(e -> abrirDialogoCanjear());

        botones.add(btnRegistrar);
        botones.add(btnVerPerfil);
        botones.add(btnVerRutina);
        botones.add(btnActualizarPeso);
        botones.add(btnCanjear);

        add(title, BorderLayout.NORTH);
        add(botones, BorderLayout.CENTER);
    }

    public void configurarParaRol(String rol, Cliente clienteLogueado) {
        this.rol = rol;
        this.clienteLogueado = clienteLogueado;

        btnRegistrar.setVisible("ADMIN".equals(rol));
        btnCanjear.setVisible("ADMIN".equals(rol));
        
        if ("CLIENTE".equals(rol)) {
            btnActualizarPeso.setText("Actualizar mi Peso");
            btnVerPerfil.setText("Ver mi Perfil");
            btnVerRutina.setText("Ver mi Rutina");
        }
    }

    private String obtenerCedulaInteractivamente() throws ValidacionException {
        if ("CLIENTE".equals(rol) && clienteLogueado != null) {
            return clienteLogueado.getCedula();
        }
        String cedulaInput = JOptionPane.showInputDialog(this, "Ingrese la cédula del cliente:", "Buscar Cliente", JOptionPane.QUESTION_MESSAGE);
        if (cedulaInput == null || cedulaInput.isBlank()) {
            return null;
        }
        return Validador.validarCedula(cedulaInput.trim());
    }

    private void abrirDialogoVerPerfil() {
        try {
            String cedula = obtenerCedulaInteractivamente();
            if (cedula == null) return;

            Cliente c = servicio.buscarClientePorCedula(cedula);

            JTextArea ta = new JTextArea(generarInfoPerfil(c));
            ta.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(ta), "Perfil del Cliente", JOptionPane.INFORMATION_MESSAGE);

        } catch (ValidacionException | GimnasioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public String generarInfoPerfil(Cliente c) {
        StringBuilder sb = new StringBuilder();
        sb.append("Nombre: ").append(c.getNombre()).append(" ").append(c.getApellido()).append("\n");
        sb.append("Cédula: ").append(c.getCedula()).append("\n");
        sb.append("Edad: ").append(c.getEdad()).append(" años\n");
        sb.append("Sexo: ").append(c.getSexo()).append("\n");
        sb.append("Teléfono: ").append(c.getTelefono()).append("\n");
        sb.append("Correo: ").append(c.getCorreo()).append("\n");
        sb.append("Dirección: ").append(c.getDireccion()).append("\n");
        sb.append("Peso: ").append(String.format("%.2f", c.getPeso())).append(" kg\n");
        sb.append("Altura: ").append(String.format("%.2f", c.getAltura())).append(" cm\n");
        sb.append("Plan: ").append(c.getMembresia()).append("\n");
        sb.append("Inicio: ").append(c.getMembresiaInicio()).append("\n");
        sb.append("Fin: ").append(c.getFechaVencimiento()).append("\n");
        sb.append("Pagado: $").append(String.format("%.2f", c.getValorPagado())).append("\n");
        sb.append("Objetivo: ").append(c.getObjetivo()).append("\n");
        return sb.toString();
    }

    private void abrirDialogoVerRutina() {
        try {
            String cedula = obtenerCedulaInteractivamente();
            if (cedula == null) return;
            
            Cliente c = servicio.buscarClientePorCedula(cedula);
            Rutina r = c.getRutinaAsignada();

            if (r == null) {
                JOptionPane.showMessageDialog(this, "El cliente no tiene una rutina asignada.", "Sin Rutina", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            StringBuilder sb = new StringBuilder("Rutina: " + r.getNombre() + "\n\n");
            for (Ejercicio ej : r.getEjercicios()) {
                sb.append(String.format("Día: %s - %s (%s)\n", ej.getDiaEntrenamiento(), ej.getNombre(), ej.getGrupoMuscular()));
                sb.append(String.format("  - Series: %d, Reps: %d, Peso: %.1f kg, Descanso: %s\n", ej.getSeries(), ej.getRepeticiones(), ej.getPeso(), ej.getDescanso()));
            }
            
            JTextArea ta = new JTextArea(sb.toString());
            ta.setEditable(false);
            JOptionPane.showMessageDialog(this, new JScrollPane(ta), "Rutina Asignada", JOptionPane.INFORMATION_MESSAGE);

        } catch (ValidacionException | GimnasioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void abrirDialogoActualizarPeso() {
        try {
            String cedula = obtenerCedulaInteractivamente();
            if (cedula == null) return;

            String pesoInput = JOptionPane.showInputDialog(this, "Ingrese el nuevo peso (kg):", "Actualizar Peso", JOptionPane.QUESTION_MESSAGE);
            if (pesoInput == null) return;

            double nuevoPeso = Validador.validarPeso(pesoInput);
            servicio.actualizarPesoCliente(cedula, nuevoPeso);
            JOptionPane.showMessageDialog(this, "Peso actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (ValidacionException | GimnasioException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void abrirDialogoCanjear() {
        try {
            String cedula = obtenerCedulaInteractivamente();
            if (cedula == null) return;
            
            JOptionPane.showMessageDialog(this, "Funcionalidad de canjear pendiente.", "Pendiente", JOptionPane.INFORMATION_MESSAGE);

        } catch (ValidacionException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        }
    }
}