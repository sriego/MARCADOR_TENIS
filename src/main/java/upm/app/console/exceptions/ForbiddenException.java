package upm.app.console.exceptions;

public class ForbiddenException extends RuntimeException {
    private static final String DESCRIPTION = "Acceso no permitido";

    public ForbiddenException(String message) {
        super(DESCRIPTION + ": " + message);
    }
}
