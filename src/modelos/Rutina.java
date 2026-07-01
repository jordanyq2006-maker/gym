package modelos;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Rutina implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private List<Ejercicio> ejercicios;
    private List<String> objetivos2Meses;

    public Rutina(String nombre) {
        this.nombre = nombre;
        this.ejercicios = new ArrayList<>();
        this.objetivos2Meses = new ArrayList<>();
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        this.ejercicios.add(ejercicio);
    }

    public void agregarObjetivo(String objetivo) {
        this.objetivos2Meses.add(objetivo);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Ejercicio> getEjercicios() {
        return ejercicios;
    }

    public List<String> getObjetivos2Meses() {
        return objetivos2Meses;
    }

    public void mostrar() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                     RUTINA ASIGNADA                     ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.printf("║  Nombre: %-48s║%n", nombre);
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        if (ejercicios.isEmpty()) {
            System.out.println("║  No hay ejercicios asignados                               ║");
        } else {
            for (int i = 0; i < ejercicios.size(); i++) {
                Ejercicio e = ejercicios.get(i);
                System.out.printf("║  %d. %-51s║%n", i + 1, e.getNombre());
            }
        }
        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
    }
}