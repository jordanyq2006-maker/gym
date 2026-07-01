package excepciones;

public class ValidacionException extends Exception {
    public ValidacionException(String campo, String mensaje) {
        super("Error en el campo '" + campo + "': " + mensaje + ".");
    }
}