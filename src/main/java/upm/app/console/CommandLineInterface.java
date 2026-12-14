package upm.app.console;

import upm.app.console.exceptions.BadRequestException;
import upm.app.console.exceptions.ForbiddenException;
import upm.app.data.models.Rol;
import upm.app.data.models.User;

import java.util.*;

public class CommandLineInterface {
    private static final String DELIMITADORES_COMANDOS = "[" + Delimeters.COMANDO.getValor() + "\\r\\n]";
    public static final String EXIT = "exit";

    private final View vista;
    private final Map<String, Commands> comandosMap;
    private User usuario;

    public CommandLineInterface(View vista) {
        this.vista = vista;
        this.comandosMap = new HashMap<>();
    }

    public void add(Commands comando) {
        this.comandosMap.put(comando.valor(), comando);
    }

    public boolean runCommand() {
        Scanner scanner = new Scanner(System.in).useDelimiter(DELIMITADORES_COMANDOS);
        boolean salir;
        do {
            salir = runCommand(scanner);
        } while (!salir);
        return true;
    }

    private boolean runCommand(Scanner scanner) {
        this.vista.showComando(this.nombreUsuario() + View.ESPACIO);
        String comando = scanner.next();

        if (!this.comandosMap.containsKey(comando)) {
            throw new BadRequestException("El comando: " + comando + " no existe");
        }
        if (!this.comandosMap.get(comando).rolesValidos().contains(this.rolUsuario())) {
            throw new ForbiddenException("Rol no permitido");
        }
        String[] atributos = this.scanAtributosNecesarios(scanner, comando);
        if (EXIT.equals(comando)) {
            this.vista.showWhite("Has salido del sistema.");
            return true;
        } else {
            this.comandosMap.get(comando).execute(atributos);
        }
        return false;
    }

    private String[] scanAtributosNecesarios(Scanner scanner, String comando) {
        List<String> atributosEsperados = comandosMap.get(comando).params();
        if (atributosEsperados.isEmpty()) {
            return new String[0];
        }
        String[] atributos = scanner.next().split(Delimeters.PARAMETROS.getValor());
        if (atributosEsperados.size() != atributos.length) {
            throw new IllegalArgumentException("Error en el nº de parametros. Valores encontrados " + Arrays.toString(atributos));
        }
        return atributos;
    }

    private String nombreUsuario() {
        if (!Objects.isNull(this.usuario)) {
            return usuario.getNombreCompleto();
        } else {
            return "";
        }
    }

    private Rol rolUsuario() {
        if (!Objects.isNull(this.usuario)) {
            return usuario.getRol();
        } else {
            return Rol.NONE;
        }
    }

    public void help() {
        this.vista.showWhite("OPCIONES:" + View.SALTO_LINEA);
        for (Commands comandos : this.comandosMap.values()) {
            if (comandos.rolesValidos().contains(this.rolUsuario())) {
                this.vista.showPurple(View.TABULADOR + comandos.help() + View.SALTO_LINEA);
            }
        }
    }

    public void setUser(User usuario) {
        this.usuario = usuario;
    }

}
