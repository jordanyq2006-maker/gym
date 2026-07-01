package excepciones;

public class MembresiaException extends GimnasioException {
    public MembresiaException(String mensaje) {
        super(mensaje, "M001");
    }
}