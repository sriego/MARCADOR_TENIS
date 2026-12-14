package upm.app.data.models;

import upm.app.data.models.exceptions.InvalidAttributeException;

public class Court extends Entity {
    private String nombre;
    private String direccion;
    private boolean cubierto;

    public Court(String nombre, String direccion, boolean cubierto) {
        setNombre(nombre);
        this.direccion = direccion;
        this.cubierto = cubierto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new InvalidAttributeException("Este campo es obligatorio.");
        }
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean isCubierto() {
        return cubierto;
    }

    public void setCubierto(boolean cubierto) {
        this.cubierto = cubierto;
    }

    @Override
    public String toString() {
        return "PISTA\n" +
                "--> Nombre:'" + nombre + "' \n" +
                "--> Direccion:'" + direccion + "' \n" +
                "--> Cubierto:" + cubierto + "' ";
    }
}
