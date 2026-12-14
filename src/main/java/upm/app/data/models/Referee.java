package upm.app.data.models;

import upm.app.data.models.exceptions.InvalidAttributeException;

public class Referee extends User {
    private Integer codigo;
    private String categoria;

    public Referee(String dni, String nombreCompleto, Integer telefono, Integer edad, String sexo, String password, Integer codigoArbrito, String categoria) {
        super(dni, nombreCompleto, telefono, edad, sexo, password);
        this.codigo = codigoArbrito;
        this.categoria = categoria;
        this.setRol(Rol.REFEREE);
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        if (codigo == null) {
            throw new InvalidAttributeException("Este campo es obligatorio.");
        }
        this.codigo = codigo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
