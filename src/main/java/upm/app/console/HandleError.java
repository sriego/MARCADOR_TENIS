package upm.app.console;

public class HandleError {
    private final CommandLineInterface cli;
    private final View vista;

    public HandleError(CommandLineInterface cli, View vista) {
        this.cli = cli;
        this.vista = vista;
    }

    public void handlesErrors() {
        boolean salir = false;
        while (!salir) {
            try {
                salir = this.cli.runCommand();
            } catch (Exception e) {
                this.vista.showError(">>> ERROR (" + e.getClass().getSimpleName() + ") >>>" + e.getMessage());
            }
        }
    }
}
