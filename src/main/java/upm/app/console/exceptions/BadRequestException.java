package upm.app.console.exceptions;

public class BadRequestException extends RuntimeException {
    private static final String DESCRIPTION = "Solicitud invalida";

    public BadRequestException(String message) {
        super(DESCRIPTION + ": " + message);
    }
}
