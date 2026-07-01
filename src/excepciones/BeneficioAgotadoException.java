package excepciones;

public class BeneficioAgotadoException extends GimnasioException {
    public BeneficioAgotadoException(String beneficio) {
        super("Se han agotado los beneficios de '" + beneficio + "' para este cliente.", "B001");
    }
}