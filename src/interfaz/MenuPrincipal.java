package interfaz;

import excepciones.*;
import modelos.Cliente;
import modelos.Coach;
import modelos.Rutina;
import servicios.GimnasioService;
import servicios.RutinaFactory;
import servicios.Validador;

import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {

    private static final Scanner sc = new Scanner(System.in);
    private static final GimnasioService servicio = new GimnasioService();

    public static void main(String[] args) {
        mostrarBienvenida();
        boolean ejecutar = true;
        while (ejecutar) {
            mostrarMenuPrincipal();
            int opcion = leerOpcionMenu(1, 4);
            switch (opcion) {
                case 1 -> menuCliente();
                case 2 -> menuCoach();
                case 3 -> menuAdmin();
                case 4 -> {
                    System.out.println("\n   ¡Hasta pronto! Sigue entrenando duro.");
                    System.out.println("═".repeat(60) + "\n");
                    ejecutar = false;
                }
            }
        }
    }


    private static void mostrarMenuPrincipal() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║              AVANZE GYM  — MENÚ PRINCIPAL               ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║   1.    Área de Cliente                                 ║");
        System.out.println("║   2.    Área de Coach                                   ║");
        System.out.println("║   3.    Área de Administración                          ║");
        System.out.println("║   4.    Salir                                            ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.print("    Seleccione una opción: ");
    }


    private static void menuCliente() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n╔══════════════════════════════════════════════════════════╗");
            System.out.println("║                 ÁREA DE CLIENTE                         ║");
            System.out.println("╠══════════════════════════════════════════════════════════╣");
            System.out.println("║   1.  Registrar nuevo cliente                            ║");
            System.out.println("║   2.  Ver mi perfil                                      ║");
            System.out.println("║   3.  Ver mi rutina asignada                             ║");
            System.out.println("║   4.  Actualizar mi peso                                 ║");
            System.out.println("║   5.  Usar pase gratis (invitado) ( PREMIUM )            ║");
            System.out.println("║   6.  Usar pre-entreno gratis ( PREMIUM )                ║");
            System.out.println("║   7.  Ver objetivos a 2 meses                            ║");
            System.out.println("║   8.  Volver al menú principal                           ║");
            System.out.println("╚══════════════════════════════════════════════════════════╝");
            System.out.print("   Seleccione una opción: ");

            int op = leerOpcionMenu(1, 8);
            switch (op) {
                case 1 -> registrarCliente();
                case 2 -> verPerfil();
                case 3 -> verRutina();
                case 4 -> actualizarPeso();
                case 5 -> usarPaseGratis();
                case 6 -> usarPreEntreno();
                case 7 -> verObjetivos();
                case 8 -> volver = true;
            }
        }
    }


    private static void registrarCliente() {
        System.out.println("\n  ── REGISTRO DE NUEVO CLIENTE ──────────────────────────");

        String cedula   = pedirDatoValidado("  Cédula (10 dígitos)       : ", "cedula");
        String nombre   = pedirDatoValidado("  Nombre                    : ", "nombre");
        String apellido = pedirDatoValidado("  Apellido                  : ", "apellido");
        String fechaNacimientoStr = pedirDatoValidado("  Fecha de nacimiento (yyyy-MM-dd): ", "fechaNacimiento");
        double peso     = pedirNumeroValidado("  Peso (kg, ej: 75.5)       : ", "peso");
        double altura   = pedirNumeroValidado("  Altura (cm, ej: 175)      : ", "altura");
        String telefono = pedirDatoValidado("  Teléfono (0XXXXXXXXX)     : ", "telefono");
        String correo   = pedirDatoValidado("  Correo electrónico        : ", "correo");
        String sexo     = "Masculino";
        String direccion = "No especificada";

        Cliente.TipoMembresia tipo = pedirMembresia();

        try {
            java.time.LocalDate fechaNacimiento = java.time.LocalDate.parse(fechaNacimientoStr);
            Cliente nuevo = new Cliente(cedula, nombre, apellido, fechaNacimiento,
                    sexo, telefono, correo, direccion, peso, altura, tipo,
                    java.time.LocalDate.now(), java.time.LocalDate.now().plusMonths(1), 25.0);
            servicio.registrarCliente(nuevo);
            System.out.println("\n   Cliente registrado exitosamente.");
            System.out.println("   Se le ha asignado la rutina " +
                    (tipo == Cliente.TipoMembresia.PREMIUM ? " ELITE TOTAL BODY (Premium)" : " START FIT (Básica)"));
            nuevo.mostrarPerfil();
        } catch (GimnasioException e) {
            mostrarError(e.toString());
        }
    }


    private static void verPerfil() {
        System.out.print("\n  Ingrese su cédula: ");
        String cedula = sc.nextLine().trim();
        try {
            cedula = Validador.validarCedula(cedula);
            Cliente c = servicio.buscarClientePorCedula(cedula);
            c.mostrarPerfil();
        } catch (ValidacionException e) {
            mostrarError(e.getMessage());
        } catch (GimnasioException e) {
            mostrarError(e.getMessage());
        }
    }


    private static void verRutina() {
        System.out.print("\n  Ingrese su cédula: ");
        String cedula = sc.nextLine().trim();
        try {
            cedula = Validador.validarCedula(cedula);
            Cliente c = servicio.buscarClientePorCedula(cedula);
            if (c.getRutinaAsignada() == null) {
                System.out.println("    No tiene una rutina asignada aún. Contacte a su coach.");
                return;
            }
            c.getRutinaAsignada().mostrar();
        } catch (ValidacionException e) {
            mostrarError(e.getMessage());
        } catch (GimnasioException e) {
            mostrarError(e.getMessage());
        }
    }


    private static void actualizarPeso() {
        System.out.print("\n  Ingrese su cédula: ");
        String cedula = sc.nextLine().trim();
        try {
            cedula = Validador.validarCedula(cedula);
            Cliente c = servicio.buscarClientePorCedula(cedula);
            System.out.printf("  Peso actual: %.1f kg%n", c.getPeso());
            double nuevoPeso = pedirNumeroValidado("  Nuevo peso (kg): ", "peso");
            servicio.actualizarPesoCliente(cedula, nuevoPeso);
            System.out.printf("   Peso actualizado: %.1f kg  (IMC actualizado: %.2f)%n",
                    nuevoPeso, c.getIMC());
        } catch (ValidacionException e) {
            mostrarError(e.getMessage());
        } catch (GimnasioException e) {
            mostrarError(e.getMessage());
        }
    }


    private static void usarPaseGratis() {
        System.out.print("\n  Ingrese su cédula: ");
        String cedula = sc.nextLine().trim();
        try {
            cedula = Validador.validarCedula(cedula);
            Cliente c = servicio.buscarClientePorCedula(cedula);
            System.out.println("  Pases gratis disponibles: " + c.getPasesGratisDisponibles() + "/3");
            System.out.print("  ¿Confirma usar un pase gratis para un invitado? (s/n): ");
            String conf = sc.nextLine().trim().toLowerCase();
            if (conf.equals("s") || conf.equals("si") || conf.equals("sí")) {
                servicio.usarPaseGratis(cedula);
                System.out.println("   Pase gratis utilizado. Pases restantes: " + c.getPasesGratisDisponibles());
            } else {
                System.out.println("    Operación cancelada.");
            }
        } catch (ValidacionException e) {
            mostrarError(e.getMessage());
        } catch (BeneficioAgotadoException e) {
            mostrarError("Ya no tienes pases gratis disponibles. Usaste los 3/3.");
        } catch (MembresiaException e) {
            mostrarError(e.getMessage() + " Considera actualizar a membresía Premium.");
        } catch (GimnasioException e) {
            mostrarError(e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
        }
    }


    private static void usarPreEntreno() {
        System.out.print("\n  Ingrese su cédula: ");
        String cedula = sc.nextLine().trim();
        try {
            cedula = Validador.validarCedula(cedula);
            Cliente c = servicio.buscarClientePorCedula(cedula);
            System.out.println("  Pre-entrenos disponibles: " + c.getPreEntrenosGratisDisponibles() + "/4");
            System.out.print("  ¿Confirma canjear un pre-entreno gratis? (s/n): ");
            String conf = sc.nextLine().trim().toLowerCase();
            if (conf.equals("s") || conf.equals("si") || conf.equals("sí")) {
                servicio.usarPreEntreno(cedula);
                System.out.println("   Pre-entreno registrado. Restantes: " + c.getPreEntrenosGratisDisponibles());
            } else {
                System.out.println("  ↩️  Operación cancelada.");
            }
        } catch (ValidacionException e) {
            mostrarError(e.getMessage());
        } catch (BeneficioAgotadoException e) {
            mostrarError("Ya consumiste todos tus pre-entrenos gratis (4/4).");
        } catch (MembresiaException e) {
            mostrarError(e.getMessage() + " Considera actualizar a membresía Premium.");
        } catch (GimnasioException e) {
            mostrarError(e.getMessage());
        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
        }
    }


    private static void verObjetivos() {
        System.out.print("\n  Ingrese su cédula: ");
        String cedula = sc.nextLine().trim();
        try {
            cedula = Validador.validarCedula(cedula);
            Cliente c = servicio.buscarClientePorCedula(cedula);
            Rutina r = c.getRutinaAsignada();
            if (r == null || r.getObjetivos2Meses() == null) {
                System.out.println("    No hay objetivos registrados aún.");
                return;
            }
            System.out.println("\n   OBJETIVOS A 2 MESES — " + c.getNombreCompleto().toUpperCase());
            System.out.println("  " + "─".repeat(55));
            for (String obj : r.getObjetivos2Meses()) {
                System.out.println("   ✔ " + obj);
            }
            System.out.println();
        } catch (ValidacionException e) {
            mostrarError(e.getMessage());
        } catch (GimnasioException e) {
            mostrarError(e.getMessage());
        }
    }


    private static void menuCoach() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n╔══════════════════════════════════════════════════════════╗");
            System.out.println("║                 ÁREA DE COACH                           ║");
            System.out.println("╠══════════════════════════════════════════════════════════╣");
            System.out.println("║   1.  Ver lista de clientes                              ║");
            System.out.println("║   2.  Ver perfil de un cliente                           ║");
            System.out.println("║   3.  Asignar rutina Premium a cliente                   ║");
            System.out.println("║   4.  Asignar rutina Básica a cliente                    ║");
            System.out.println("║   5.  Ver rutina Premium disponible                      ║");
            System.out.println("║   6.  Ver rutina Básica disponible                       ║");
            System.out.println("║   7.  Ver lista de coaches                               ║");
            System.out.println("║   8.  Volver                                             ║");
            System.out.println("╚══════════════════════════════════════════════════════════╝");
            System.out.print("   Seleccione una opción: ");

            int op = leerOpcionMenu(1, 8);
            switch (op) {
                case 1 -> listarClientes();
                case 2 -> verPerfil();
                case 3 -> asignarRutina(true);
                case 4 -> asignarRutina(false);
                case 5 -> RutinaFactory.crearRutinaPremium().mostrar();
                case 6 -> RutinaFactory.crearRutinaBasica().mostrar();
                case 7 -> listarCoaches();
                case 8 -> volver = true;
            }
        }
    }

    private static void listarClientes() {
        List<Cliente> clientes = servicio.obtenerTodosLosClientes();
        System.out.println("\n  ── LISTA DE CLIENTES (" + clientes.size() + " registrados) ─────────────────");
        System.out.printf("  %-12s %-22s %-8s %-10s%n", "CÉDULA", "NOMBRE COMPLETO", "EDAD", "MEMBRESÍA");
        System.out.println("  " + "─".repeat(56));
        for (Cliente c : clientes) {
            System.out.printf("  %-12s %-22s %-8d %-10s%n",
                    c.getCedula(), c.getNombreCompleto(), c.getEdad(),
                    c.esPremium() ? " PREMIUM" : " BÁSICA");
        }
        System.out.println();
    }

    private static void listarCoaches() {
        List<Coach> coaches = servicio.obtenerTodosLosCoaches();
        System.out.println("\n  ── LISTA DE COACHES ──────────────────────────────────");
        for (Coach coach : coaches) {
            coach.mostrarPerfil();
        }
    }

    private static void asignarRutina(boolean premium) {
        System.out.print("\n  Ingrese la cédula del cliente: ");
        String cedula = sc.nextLine().trim();
        try {
            cedula = Validador.validarCedula(cedula);
            Cliente c = servicio.buscarClientePorCedula(cedula);
            if (premium && !c.esPremium()) {
                mostrarError("El cliente " + c.getNombreCompleto() + " no tiene membresía Premium.");
                return;
            }
            Rutina rutina = premium
                    ? RutinaFactory.crearRutinaPremium()
                    : RutinaFactory.crearRutinaBasica();
            servicio.asignarRutinaPersonalizada(cedula, rutina);
            System.out.println("   Rutina " + rutina.getNombre() + " asignada a " + c.getNombreCompleto());
        } catch (ValidacionException e) {
            mostrarError(e.getMessage());
        } catch (GimnasioException e) {
            mostrarError(e.getMessage());
        }
    }

    private static void menuAdmin() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n╔══════════════════════════════════════════════════════════╗");
            System.out.println("║                 ÁREA DE ADMINISTRACIÓN                  ║");
            System.out.println("╠══════════════════════════════════════════════════════════╣");
            System.out.println("║   1.  Ver todos los clientes                             ║");
            System.out.println("║   2.  Ver todos los coaches                              ║");
            System.out.println("║   3.  Estadísticas del gimnasio                          ║");
            System.out.println("║   4.  Volver                                             ║");
            System.out.println("╚══════════════════════════════════════════════════════════╝");
            System.out.print("   Seleccione una opción: ");

            int op = leerOpcionMenu(1, 4);
            switch (op) {
                case 1 -> listarClientes();
                case 2 -> listarCoaches();
                case 3 -> mostrarEstadisticas();
                case 4 -> volver = true;
            }
        }
    }

    private static void mostrarEstadisticas() {
        List<Cliente> todos = servicio.obtenerTodosLosClientes();
        long premium = todos.stream().filter(Cliente::esPremium).count();
        long basica  = todos.size() - premium;

        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                 ESTADÍSTICAS DEL GIMNASIO               ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.printf("║   Total clientes:   %-36d ║%n", todos.size());
        System.out.printf("║   Membresía Premium:%-36d ║%n", premium);
        System.out.printf("║   Membresía Básica: %-36d ║%n", basica);
        System.out.printf("║   Coaches activos:  %-36d ║%n", servicio.obtenerTodosLosCoaches().size());
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
    }



    private static void mostrarBienvenida() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                                                          ║");
        System.out.println("║              AVANZE GYM — SISTEMA DE GESTIÓN            ║");
        System.out.println("║                                                          ║");
        System.out.println("║     Tu progreso, nuestra pasión. ¡Bienvenidooooo!        ║");
        System.out.println("║                                                          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }

    private static int leerOpcionMenu(int min, int max) {
        while (true) {
            try {
                String linea = sc.nextLine();
                return Validador.validarOpcionMenu(linea, min, max);
            } catch (ValidacionException e) {
                System.out.print("  error " + e.getMessage() + ". Intente de nuevo: ");
            }
        }
    }

    private static String pedirDatoValidado(String prompt, String tipo) {
        while (true) {
            System.out.print(prompt);
            String valor = sc.nextLine().trim();
            try {
                return switch (tipo) {
                    case "cedula"   -> Validador.validarCedula(valor);
                    case "nombre"   -> Validador.validarNombre(valor, "Nombre");
                    case "apellido" -> Validador.validarNombre(valor, "Apellido");
                    case "fechaNacimiento" -> Validador.validarFechaNacimiento(valor).toString();
                    case "telefono" -> Validador.validarTelefono(valor);
                    case "correo"   -> Validador.validarCorreo(valor);
                    default -> valor;
                };
            } catch (ValidacionException e) {
                System.out.println("  error  " + e.getMessage());
            }
        }
    }


    private static double pedirNumeroValidado(String prompt, String tipo) {
        while (true) {
            System.out.print(prompt);
            String valor = sc.nextLine().trim();
            try {
                return switch (tipo) {
                    case "edad"   -> Validador.validarEdad(valor);
                    case "peso"   -> Validador.validarPeso(valor);
                    case "altura" -> Validador.validarAltura(valor);
                    default       -> Double.parseDouble(valor);
                };
            } catch (ValidacionException e) {
                System.out.println("  error  " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("  error,  Ingrese un número válido.");
            }
        }
    }


    private static Cliente.TipoMembresia pedirMembresia() {
        while (true) {
            System.out.println("  Tipo de membresía:");
            System.out.println("    1.  BÁSICA");
            System.out.println("    2.  PREMIUM (pases gratis + pre-entrenos)");
            System.out.print("  Seleccione (1/2): ");
            String op = sc.nextLine().trim();
            if (op.equals("1")) return Cliente.TipoMembresia.BASICA;
            if (op.equals("2")) return Cliente.TipoMembresia.PREMIUM;
            System.out.println("    Opción inválida. Ingrese 1 para BÁSICA o 2 para PREMIUM.");
        }
    }

    private static void mostrarError(String mensaje) {
        System.out.println("\n  ╔══════════════════════════════════════════════════════╗");
        System.out.printf("  ║ %-51s║%n", mensaje.length() > 51 ? mensaje.substring(0, 48) + "..." : mensaje);
        System.out.println("  ╚══════════════════════════════════════════════════════╝");
    }
}
