package upm.app.data.models;

public enum Sexo {
    FEMENINO, MASCULINO;

    public static Sexo fromString(String sexo) {
        try {
            return Sexo.valueOf(sexo.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Este sexo no es admitido: " + sexo);
        }
    }

}
