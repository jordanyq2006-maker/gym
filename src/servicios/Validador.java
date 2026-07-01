package servicios;

import excepciones.ValidacionException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Validador {

    public static String validarCedula(String cedula) throws ValidacionException {
        if (cedula == null || cedula.isBlank()) {
            throw new ValidacionException("Cédula", "no puede estar vacía");
        }
        String limpia = cedula.trim();
        if (!limpia.matches("\\d{10}")) {
            throw new ValidacionException("Cédula", "debe tener 10 dígitos.");
        }

        int provincia = Integer.parseInt(limpia.substring(0, 2));
        if ((provincia < 1 || provincia > 24) && provincia != 30) {
            throw new ValidacionException("Cédula", "código de provincia inválido.");
        }

        int tercerDigito = Integer.parseInt(limpia.substring(2, 3));
        if (tercerDigito < 0 || tercerDigito > 5) {
            throw new ValidacionException("Cédula", "tercer dígito inválido.");
        }

        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int producto = Integer.parseInt(limpia.substring(i, i + 1)) * coeficientes[i];
            suma += (producto >= 10) ? producto - 9 : producto;
        }

        int digitoVerificador = (suma % 10 == 0) ? 0 : 10 - (suma % 10);

        if (digitoVerificador != Integer.parseInt(limpia.substring(9, 10))) {
            throw new ValidacionException("Cédula", "inválida según el algoritmo de verificación.");
        }

        return limpia;
    }

    public static String validarNombre(String nombre, String campo) throws ValidacionException {
        if (nombre == null || nombre.isBlank()) {
            throw new ValidacionException(campo, "no puede estar vacío");
        }
        String limpio = nombre.trim();
        if (!limpio.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]{2,40}")) {
            throw new ValidacionException(campo, "solo debe contener letras y tener entre 2 y 40 caracteres");
        }
        return limpio;
    }

    public static LocalDate validarFechaNacimiento(String fechaStr) throws ValidacionException {
        LocalDate fecha = validarFecha(fechaStr, "Fecha de nacimiento no válida.");
        int edad = java.time.Period.between(fecha, LocalDate.now()).getYears();
        if (edad < 15) {
            throw new ValidacionException("Edad", "el cliente debe tener al menos 15 años.");
        }
        return fecha;
    }

    public static double validarPeso(String pesoStr) throws ValidacionException {
        if (pesoStr == null || pesoStr.isBlank()) {
            throw new ValidacionException("Peso", "no puede estar vacío");
        }
        try {
            double peso = Double.parseDouble(pesoStr.trim().replace(",", "."));
            if (peso <= 0) {
                throw new ValidacionException("Peso", "debe ser un valor positivo.");
            }
            return peso;
        } catch (NumberFormatException e) {
            throw new ValidacionException("Peso", "debe ser un número válido (ej: 75.5)");
        }
    }

    public static double validarAltura(String alturaStr) throws ValidacionException {
        if (alturaStr == null || alturaStr.isBlank()) {
            throw new ValidacionException("Altura", "no puede estar vacía");
        }
        try {
            double altura = Double.parseDouble(alturaStr.trim().replace(",", "."));
            if (altura <= 0) {
                throw new ValidacionException("Altura", "debe ser un valor positivo.");
            }
            return altura;
        } catch (NumberFormatException e) {
            throw new ValidacionException("Altura", "debe ser un número válido en cm (ej: 175)");
        }
    }

    public static String validarTelefono(String tel) throws ValidacionException {
        if (tel == null || tel.isBlank()) {
            throw new ValidacionException("Teléfono", "no puede estar vacío");
        }
        String limpio = tel.replaceAll("[\\s\\-]", "");
        if (!limpio.matches("0[0-9]{9}")) {
            throw new ValidacionException("Teléfono", "debe ser un número ecuatoriano válido de 10 dígitos (ej: 0999123456)");
        }
        return limpio;
    }

    public static String validarCorreo(String correo) throws ValidacionException {
        if (correo == null || correo.isBlank()) {
            throw new ValidacionException("Correo", "no puede estar vacío");
        }
        String limpio = correo.trim().toLowerCase();
        if (!limpio.matches("^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-z]{2,}$")) {
            throw new ValidacionException("Correo", "formato inválido (ej: usuario@gmail.com)");
        }
        return limpio;
    }

    public static LocalDate validarFecha(String fechaStr, String mensajeError) throws ValidacionException {
        if (fechaStr == null || fechaStr.isBlank()) {
            throw new ValidacionException("Fecha", "no puede estar vacía.");
        }
        try {
            return LocalDate.parse(fechaStr.trim());
        } catch (DateTimeParseException e) {
            throw new ValidacionException("Fecha", mensajeError + " Formato debe ser yyyy-MM-dd.");
        }
    }

    public static void validarRangoFechas(LocalDate inicio, LocalDate fin) throws ValidacionException {
        if (fin.isBefore(inicio)) {
            throw new ValidacionException("Fechas", "la fecha final no puede ser anterior a la fecha inicial.");
        }
    }

    public static int validarOpcionMenu(String opcionStr, int min, int max) throws ValidacionException {
        if (opcionStr == null || opcionStr.isBlank()) {
            throw new ValidacionException("Opción", "no puede estar vacía");
        }
        try {
            int opcion = Integer.parseInt(opcionStr.trim());
            if (opcion < min || opcion > max) {
                throw new ValidacionException("Opción", "debe estar entre " + min + " y " + max);
            }
            return opcion;
        } catch (NumberFormatException e) {
            throw new ValidacionException("Opción", "debe ser un número válido");
        }
    }

    public static int validarEdad(String edadStr) throws ValidacionException {
        if (edadStr == null || edadStr.isBlank()) {
            throw new ValidacionException("Edad", "no puede estar vacía");
        }
        try {
            int edad = Integer.parseInt(edadStr.trim());
            if (edad < 15 || edad > 100) {
                throw new ValidacionException("Edad", "debe estar entre 15 y 100 años");
            }
            return edad;
        } catch (NumberFormatException e) {
            throw new ValidacionException("Edad", "debe ser un número válido");
        }
    }
}