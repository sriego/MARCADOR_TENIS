package upm.app.data.models;

import upm.app.data.models.exceptions.InvalidAttributeException;

public class User extends Entity {
    public static final Integer MIN_EDAD = 16;
    public static final Integer MAX_EDAD = 65;

    private String dni;
    private String nombreCompleto;
    private Integer telefono;
    private Integer edad;
    private Sexo sexo;
    private String password;
    private Rol rol;


    public User(String dni, String nombreCompleto, Integer telefono, Integer edad, String sexo, String password) {
        setDni(dni);
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        setEdad(edad);
        setSexo(sexo);
        this.password = password;
        this.rol = Rol.JUGADOR;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        if (dni == null || dni.trim().isEmpty()) {
            throw new InvalidAttributeException("Este campo es obligatorio.");
        }
        this.dni = dni;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public int getEdad() {//TODO menor y mayor
        return edad;
    }

    public void setEdad(int edad) {
        if (edad < MIN_EDAD) {
            throw new InvalidAttributeException("Tienes que tener como minimo" + MIN_EDAD + "años");
        } else if (edad > MAX_EDAD) {
            throw new InvalidAttributeException("Tienes que tener como maximo" + MAX_EDAD + "años");
        }
        this.edad = edad;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = Sexo.fromString(sexo);
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return "USUARIO\n" +
                "--> DNI: '" + dni + "' \n" +
                "--> Nombre Completo: '" + nombreCompleto + "' \n" +
                "--> Telefono: " + telefono + "\n" +
                "--> Edad: " + edad + "\n" +
                "--> Sexo: " + sexo + "\n" +
                "--> Rol: " + rol + "\n" +
                "--> Password: '" + password + "'";
    }
}



