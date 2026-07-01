package modelos;

import java.io.Serializable;

public class Coach implements Serializable {
    private static final long serialVersionUID = 1L;
    private String cedula;
    private String nombre;
    private String apellido;
    private String especialidad;
    private String telefono;
    private String correo;
    private String horario;

    public Coach(String cedula, String nombre, String apellido, String especialidad, String telefono, String correo, String horario) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.correo = correo;
        this.horario = horario;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getHorario() {
        return horario;
    }

    @Override
    public String toString() {
        return "Coach: " + nombre + " " + apellido + " (" + especialidad + ")";
    }

    public void mostrarPerfil() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                  PERFIL DEL COACH                       ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.printf("║  Cédula: %-50s║%n", cedula);
        System.out.printf("║  Nombre: %-50s║%n", nombre + " " + apellido);
        System.out.printf("║  Especialidad: %-43s║%n", especialidad);
        System.out.printf("║  Teléfono: %-47s║%n", telefono);
        System.out.printf("║  Correo: %-49s║%n", correo);
        System.out.printf("║  Horario: %-48s║%n", horario);
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }
}