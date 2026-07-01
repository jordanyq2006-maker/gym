package modelos;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;

public class Cliente implements Serializable {
    private static final long serialVersionUID = 1L;
    private String cedula;
    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private String sexo;
    private String telefono;
    private String correo;
    private String direccion;
    private double peso;
    private double altura;
    private TipoMembresia membresia;
    private LocalDate membresiaInicio;
    private LocalDate fechaVencimiento;
    private double valorPagado;
    private Rutina rutinaAsignada;
    private String objetivo;
    private int pasesGratisDisponibles;
    private int preEntrenosGratisDisponibles;

    public enum TipoMembresia implements Serializable {
        BASICA, PREMIUM;
        private static final long serialVersionUID = 1L;
    }

    public Cliente(String cedula, String nombre, String apellido, LocalDate fechaNacimiento, String sexo, String telefono, String correo, String direccion, double peso, double altura, TipoMembresia tipoMembresia, LocalDate membresiaInicio, LocalDate fechaVencimiento, double valorPagado) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.peso = peso;
        this.altura = altura;
        this.membresia = tipoMembresia;
        this.membresiaInicio = membresiaInicio;
        this.fechaVencimiento = fechaVencimiento;
        this.valorPagado = valorPagado;
        this.objetivo = "No definido";

        if (esPremium()) {
            this.pasesGratisDisponibles = 1;
            this.preEntrenosGratisDisponibles = 1;
        } else {
            this.pasesGratisDisponibles = 0;
            this.preEntrenosGratisDisponibles = 0;
        }
    }

    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getNombreCompleto() { return nombre + " " + apellido; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getSexo() { return sexo; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getDireccion() { return direccion; }
    public double getPeso() { return peso; }
    public double getAltura() { return altura; }
    public TipoMembresia getMembresia() { return membresia; }
    public LocalDate getMembresiaInicio() { return membresiaInicio; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public double getValorPagado() { return valorPagado; }
    public Rutina getRutinaAsignada() { return rutinaAsignada; }
    public String getObjetivo() { return objetivo; }
    public int getPasesGratisDisponibles() { return pasesGratisDisponibles; }
    public int getPreEntrenosGratisDisponibles() { return preEntrenosGratisDisponibles; }

    public int getEdad() {
        if (fechaNacimiento == null) return 0;
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public boolean esPremium() {
        return membresia == TipoMembresia.PREMIUM;
    }

    public double getIMC() {
        if (altura <= 0) return 0;
        double alturaEnMetros = altura / 100.0;
        return peso / (alturaEnMetros * alturaEnMetros);
    }
    
    public void usarPaseGratis() {
        if (this.pasesGratisDisponibles > 0) {
            this.pasesGratisDisponibles--;
        }
    }

    public void usarPreEntreno() {
        if (this.preEntrenosGratisDisponibles > 0) {
            this.preEntrenosGratisDisponibles--;
        }
    }

    public void mostrarPerfil() {
        System.out.println("\n--- PERFIL DEL CLIENTE ---");
        System.out.println("Cédula: " + cedula);
        System.out.println("Nombre: " + getNombreCompleto());
        System.out.println("Edad: " + getEdad() + " años");
        System.out.println("Sexo: " + sexo);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Correo: " + correo);
        System.out.println("Dirección: " + direccion);
        System.out.println("Peso: " + String.format("%.2f", peso) + " kg");
        System.out.println("Altura: " + String.format("%.0f", altura) + " cm");
        System.out.println("IMC: " + String.format("%.2f", getIMC()));
        System.out.println("Membresía: " + membresia);
        System.out.println("Fecha de Inicio: " + membresiaInicio);
        System.out.println("Fecha de Vencimiento: " + fechaVencimiento);
        System.out.println("Valor Pagado: $" + String.format("%.2f", valorPagado));
        System.out.println("Objetivo: " + objetivo);
        if (esPremium()) {
            System.out.println("Pases gratis disponibles: " + pasesGratisDisponibles);
            System.out.println("Pre-entrenos disponibles: " + preEntrenosGratisDisponibles);
        }
        System.out.println("--------------------------\n");
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setPeso(double peso) { this.peso = peso; }
    public void setAltura(double altura) { this.altura = altura; }
    public void setMembresia(TipoMembresia membresia) { this.membresia = membresia; }
    public void setMembresiaInicio(LocalDate membresiaInicio) { this.membresiaInicio = membresiaInicio; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public void setValorPagado(double valorPagado) { this.valorPagado = valorPagado; }
    public void setRutinaAsignada(Rutina rutina) { this.rutinaAsignada = rutina; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }
}