package servicios;

import modelos.Ejercicio;
import modelos.Rutina;

public class RutinaFactory {

    public static Rutina crearRutinaBasica() {
        Rutina rutina = new Rutina("Rutina Básica");
        rutina.agregarEjercicio(new Ejercicio("Press de banca", "Pecho", 3, 10, 50, "60s", "Lunes"));
        rutina.agregarEjercicio(new Ejercicio("Sentadillas", "Pierna", 3, 12, 60, "60s", "Miércoles"));
        rutina.agregarEjercicio(new Ejercicio("Remo con barra", "Espalda", 3, 10, 40, "60s", "Viernes"));
        return rutina;
    }

    public static Rutina crearRutinaPremium() {
        Rutina rutina = new Rutina("Rutina Premium");
        rutina.agregarEjercicio(new Ejercicio("Press de banca", "Pecho", 4, 8, 70, "90s", "Lunes"));
        rutina.agregarEjercicio(new Ejercicio("Aperturas con mancuernas", "Pecho", 3, 12, 20, "60s", "Lunes"));
        rutina.agregarEjercicio(new Ejercicio("Sentadillas", "Pierna", 4, 10, 80, "90s", "Miércoles"));
        rutina.agregarEjercicio(new Ejercicio("Prensa de piernas", "Pierna", 3, 15, 120, "60s", "Miércoles"));
        rutina.agregarEjercicio(new Ejercicio("Dominadas", "Espalda", 4, 8, 0, "90s", "Viernes"));
        rutina.agregarEjercicio(new Ejercicio("Remo con mancuerna", "Espalda", 3, 12, 25, "60s", "Viernes"));
        return rutina;
    }
}