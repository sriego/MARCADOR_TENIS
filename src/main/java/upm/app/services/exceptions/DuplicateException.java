package upm.app.services.exceptions;

public class DuplicateException extends RuntimeException {
    private static final String DESCRIPTION = "El atributo debe ser unico";

    public DuplicateException(String message) {
        super(DESCRIPTION + ": " + message);
    }
}
