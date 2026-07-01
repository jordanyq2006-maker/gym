package excepciones;

public class GimnasioException extends Exception {
    private final String codigoError;

    public GimnasioException(String mensaje, String codigoError) {
        super(mensaje);
        this.codigoError = codigoError;
    }

    public String getCodigoError() {
        return codigoError;
    }
}