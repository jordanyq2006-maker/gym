package modelos;

import java.io.Serializable;

public class Ejercicio implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private String grupoMuscular;
    private int series;
    private int repeticiones;
    private double peso;
    private String descanso;
    private String diaEntrenamiento;

    public Ejercicio(String nombre, String grupoMuscular, int series, int repeticiones, double peso, String descanso, String diaEntrenamiento) {
        this.nombre = nombre;
        this.grupoMuscular = grupoMuscular;
        this.series = series;
        this.repeticiones = repeticiones;
        this.peso = peso;
        this.descanso = descanso;
        this.diaEntrenamiento = diaEntrenamiento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGrupoMuscular() {
        return grupoMuscular;
    }

    public int getSeries() {
        return series;
    }

    public int getRepeticiones() {
        return repeticiones;
    }

    public double getPeso() {
        return peso;
    }

    public String getDescanso() {
        return descanso;
    }

    public String getDiaEntrenamiento() {
        return diaEntrenamiento;
    }
}