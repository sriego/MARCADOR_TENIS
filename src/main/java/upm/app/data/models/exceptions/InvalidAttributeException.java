package upm.app.data.models.exceptions;

public class InvalidAttributeException extends RuntimeException {
    private static final String DESCRIPTION = "Atributo Invalido";

    public InvalidAttributeException(String message) {
        super(DESCRIPTION + ": " + message);
    }
}
