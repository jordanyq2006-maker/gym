package servicios;

import excepciones.ClienteNoEncontradoException;
import excepciones.GimnasioException;
import excepciones.BeneficioAgotadoException;
import excepciones.MembresiaException;
import modelos.Cliente;
import modelos.Coach;
import modelos.Rutina;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GimnasioService {

    private static final String DATA_FILE = "gimnasio_datos.dat";

    private final List<Cliente> clientes = new ArrayList<>();
    private final List<Coach> coaches = new ArrayList<>();

    public GimnasioService() {
        if (!cargarDatos()) {
            cargarDatosPredefinidos();
            guardarDatos();
        }
    }

    private void cargarDatosPredefinidos() {
        // ADMINS
        clientes.add(new Cliente("1104952369", "Admin", "User", LocalDate.of(1990, 1, 1), "Masculino", "0999999999", "admin@gym.com", "Dirección Admin", 70, 175, Cliente.TipoMembresia.PREMIUM, LocalDate.now(), LocalDate.now().plusMonths(12), 35.0));
        clientes.add(new Cliente("1105000001", "Carlos", "Administrador", LocalDate.of(1985, 3, 15), "Masculino", "0998765432", "carlos.admin@gym.com", "Centro de Quito", 75, 180, Cliente.TipoMembresia.PREMIUM, LocalDate.now(), LocalDate.now().plusMonths(12), 35.0));

        // COACHES
        coaches.add(new Coach("1712345678", "Marco", "Rodríguez", "Hipertrofia y Fuerza", "0987654321", "marco.coach@avanzegym.ec", "Lun-Vie: 06:00-14:00"));
        coaches.add(new Coach("1798765432", "Valeria", "Torres", "Crossfit y Cardio", "0976543210", "valeria.coach@avanzegym.ec", "Lun-Sáb: 14:00-22:00"));
        coaches.add(new Coach("1704567890", "Roberto", "Moreno", "Boxeo y Calistenia", "0985678901", "roberto.moreno@gym.ec", "Lun-Vie: 15:00-21:00"));
        coaches.add(new Coach("1712987654", "Sofía", "Domínguez", "Pilates y Yoga", "0972345678", "sofia.dominguez@gym.ec", "Mar-Sáb: 07:00-13:00"));

        // CLIENTES
        clientes.add(new Cliente("1701234567", "Andrés", "Suárez", LocalDate.of(1998, 5, 10), "Masculino", "0991234567", "andres.suarez@gmail.com", "Av. Amazonas", 82.5, 178, Cliente.TipoMembresia.PREMIUM, LocalDate.now().minusDays(10), LocalDate.now().plusDays(20), 35.0));
        clientes.add(new Cliente("1709876543", "Gabriela", "Peña", LocalDate.of(1993, 8, 15), "Femenino", "0982345678", "gabriela.pena@hotmail.com", "Calle La Pinta", 62.0, 165, Cliente.TipoMembresia.PREMIUM, LocalDate.now().minusDays(5), LocalDate.now().plusDays(25), 35.0));
        clientes.add(new Cliente("1723456789", "Diego", "Lema", LocalDate.of(2001, 2, 20), "Masculino", "0973456789", "diego.lema@gmail.com", "Sector El Inca", 70.0, 175, Cliente.TipoMembresia.BASICA, LocalDate.now().minusDays(20), LocalDate.now().plusDays(10), 25.0));
        clientes.add(new Cliente("1734567890", "Camila", "Vargas", LocalDate.of(1996, 11, 30), "Femenino", "0964567890", "camila.vargas@yahoo.com", "Conocoto", 55.0, 160, Cliente.TipoMembresia.BASICA, LocalDate.now(), LocalDate.now().plusMonths(1), 25.0));
        clientes.add(new Cliente("1715678901", "Felipe", "Hernández", LocalDate.of(1995, 7, 22), "Masculino", "0955678901", "felipe.hernandez@gmail.com", "La Mariscal", 88.0, 182, Cliente.TipoMembresia.PREMIUM, LocalDate.now().minusDays(30), LocalDate.now().plusDays(60), 35.0));
        clientes.add(new Cliente("1726789012", "Martina", "López", LocalDate.of(2000, 12, 3), "Femenino", "0946789012", "martina.lopez@yahoo.com", "Iñaquito", 58.5, 162, Cliente.TipoMembresia.BASICA, LocalDate.now().minusDays(15), LocalDate.now().plusDays(45), 25.0));
        clientes.add(new Cliente("1737890123", "Ricardo", "Castillo", LocalDate.of(1992, 4, 18), "Masculino", "0937890123", "ricardo.castillo@hotmail.com", "Bellavista", 90.0, 185, Cliente.TipoMembresia.PREMIUM, LocalDate.now(), LocalDate.now().plusMonths(2), 35.0));
        clientes.add(new Cliente("1748901234", "Daniela", "Romero", LocalDate.of(1997, 9, 8), "Femenino", "0928901234", "daniela.romero@gmail.com", "Los Andes", 60.0, 168, Cliente.TipoMembresia.PREMIUM, LocalDate.now().minusDays(5), LocalDate.now().plusDays(55), 35.0));
    }

    public void registrarCliente(Cliente cliente) throws GimnasioException {
        boolean existe = clientes.stream()
                .anyMatch(c -> c.getCedula().equals(cliente.getCedula()) || c.getCorreo().equalsIgnoreCase(cliente.getCorreo()) || c.getTelefono().equals(cliente.getTelefono()));
        if (existe) {
            throw new GimnasioException("Ya existe un cliente con la misma cédula, correo o teléfono.", "C002");
        }
        clientes.add(cliente);
        guardarDatos();
    }

    public void actualizarCliente(Cliente clienteActualizado) throws GimnasioException {
        Optional<Cliente> clienteExistente = clientes.stream()
                .filter(c -> !c.getCedula().equals(clienteActualizado.getCedula()) && (c.getCorreo().equalsIgnoreCase(clienteActualizado.getCorreo()) || c.getTelefono().equals(clienteActualizado.getTelefono())))
                .findFirst();

        if (clienteExistente.isPresent()) {
            throw new GimnasioException("El correo o teléfono ya está en uso por otro cliente.", "C003");
        }

        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getCedula().equals(clienteActualizado.getCedula())) {
                clientes.set(i, clienteActualizado);
                guardarDatos();
                return;
            }
        }
        throw new GimnasioException("No se encontró el cliente para actualizar.", "C001");
    }

    public void eliminarCliente(String cedula) throws GimnasioException {
        boolean removed = clientes.removeIf(c -> c.getCedula().equals(cedula));
        if (removed) {
            guardarDatos();
        } else {
            throw new GimnasioException("No se encontró un cliente con la cédula especificada.", "C001");
        }
    }

    public Cliente buscarClientePorCedula(String cedula) throws GimnasioException {
        return clientes.stream()
                .filter(c -> c.getCedula().equals(cedula))
                .findFirst()
                .orElseThrow(() -> new ClienteNoEncontradoException(cedula));
    }

    public List<Cliente> obtenerTodosLosClientes() {
        return new ArrayList<>(clientes);
    }

    public List<Coach> obtenerTodosLosCoaches() {
        return new ArrayList<>(coaches);
    }

    public void asignarRutinaPersonalizada(String cedula, Rutina rutina) throws GimnasioException {
        Optional<Cliente> cliente = clientes.stream()
                .filter(c -> c.getCedula().equals(cedula))
                .findFirst();
        if (cliente.isPresent()) {
            cliente.get().setRutinaAsignada(rutina);
            guardarDatos();
        } else {
            throw new ClienteNoEncontradoException(cedula);
        }
    }

    public void actualizarPesoCliente(String cedula, double nuevoPeso) throws GimnasioException {
        Optional<Cliente> cliente = clientes.stream()
                .filter(c -> c.getCedula().equals(cedula))
                .findFirst();
        if (cliente.isPresent()) {
            cliente.get().setPeso(nuevoPeso);
            guardarDatos();
        } else {
            throw new ClienteNoEncontradoException(cedula);
        }
    }

    public void usarPaseGratis(String cedula) throws GimnasioException {
        Optional<Cliente> cliente = clientes.stream()
                .filter(c -> c.getCedula().equals(cedula))
                .findFirst();
        if (cliente.isPresent()) {
            if (!cliente.get().esPremium()) {
                throw new MembresiaException("Este beneficio solo está disponible para clientes Premium.");
            }
            if (cliente.get().getPasesGratisDisponibles() <= 0) {
                throw new BeneficioAgotadoException("pases gratis");
            }
            cliente.get().usarPaseGratis();
            guardarDatos();
        } else {
            throw new ClienteNoEncontradoException(cedula);
        }
    }

    public void usarPreEntreno(String cedula) throws GimnasioException {
        Optional<Cliente> cliente = clientes.stream()
                .filter(c -> c.getCedula().equals(cedula))
                .findFirst();
        if (cliente.isPresent()) {
            if (!cliente.get().esPremium()) {
                throw new MembresiaException("Este beneficio solo está disponible para clientes Premium.");
            }
            if (cliente.get().getPreEntrenosGratisDisponibles() <= 0) {
                throw new BeneficioAgotadoException("pre-entrenos gratis");
            }
            cliente.get().usarPreEntreno();
            guardarDatos();
        } else {
            throw new ClienteNoEncontradoException(cedula);
        }
    }

    private boolean guardarDatos() {
        try {
            PersistenciaUtils.guardar(DATA_FILE, clientes, coaches);
            return true;
        } catch (Exception e) {
            System.err.println("[Persistencia] Error al guardar datos: " + e.getMessage());
            return false;
        }
    }

    private boolean cargarDatos() {
        File f = new File(DATA_FILE);
        if (!f.exists()) return false;
        try {
            Object[] arr = PersistenciaUtils.cargar(DATA_FILE);
            if (arr != null && arr.length >= 2) {
                if (arr[0] instanceof List && arr[1] instanceof List) {
                    clientes.clear();
                    ((List<?>) arr[0]).forEach(o -> { if (o instanceof Cliente) clientes.add((Cliente) o); });
                    coaches.clear();
                    ((List<?>) arr[1]).forEach(o -> { if (o instanceof Coach) coaches.add((Coach) o); });
                    return true;
                }
            }
            return false;
        } catch (IOException | ClassNotFoundException ex) {
            System.err.println("[Persistencia] No se pudo cargar datos: " + ex.getMessage());
            return false;
        }
    }
}