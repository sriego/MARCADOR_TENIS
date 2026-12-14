package upm.app.data.models;

import upm.app.data.models.exceptions.InvalidAttributeException;

public enum  Servicio {
    SERVICE, REST;

    public static Servicio fromString(String servicio) {
        try {
            return Servicio.valueOf(servicio.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidAttributeException("No has puesto una palabra valida.");
        }
    }

    public boolean esService() {
        return this.equals(SERVICE);
    }

}
