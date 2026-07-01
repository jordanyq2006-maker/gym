package modelos;

import java.io.Serializable;

public class DiaRutina implements Serializable {
    private static final long serialVersionUID = 1L;
    private String diaSemana;
    private String grupoMuscular;
    private String[] ejercicios;
    private int series;
    private int repeticiones;

    public DiaRutina(String diaSemana, String grupoMuscular, String[] ejercicios, int series, int repeticiones) {
        this.diaSemana = diaSemana;
        this.grupoMuscular = grupoMuscular;
        this.ejercicios = ejercicios;
        this.series = series;
        this.repeticiones = repeticiones;
    }

    public String getDiaSemana() { return diaSemana; }
    public String getGrupoMuscular() { return grupoMuscular; }
    public String[] getEjercicios() { return ejercicios; }
    public int getSeries() { return series; }
    public int getRepeticiones() { return repeticiones; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("    %-10s |   %-20s | %d series x %d reps\n", diaSemana, grupoMuscular, series, repeticiones));
        for (String ej : ejercicios) {
            sb.append("      → ").append(ej).append("\n");
        }
        return sb.toString();
    }
}
