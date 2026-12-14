package upm;

import upm.app.console.CommandLineInterface;
import upm.app.console.HandleError;
import upm.app.console.View;
import upm.app.console.commands.*;
import upm.app.data.repositories.*;
import upm.app.data.repositories.map.RefereeRepositoryMap;
import upm.app.data.repositories.map.UserRepositoryMap;
import upm.app.data.repositories.map.CourtRepositoryMap;
import upm.app.data.repositories.map.MatchRepositoryMap;
import upm.app.services.CourtService;
import upm.app.services.MatchService;
import upm.app.services.RefereeService;
import upm.app.services.UserService;
import upm.app.data.repositories.TennisSeeder;

public class DependencyInjector {
    private final static DependencyInjector instace = new DependencyInjector();

    private final CommandLineInterface commandLineInterface;
    private final HandleError handleError;
    private final View vista;
    private final UserService servicioUser;
    private final UserRepository repositorioUser;
    private final CourtService servicioPista;
    private final CourtRepository repositorioPista;
    private final MatchService servicioPartido;
    private final MatchRepository repositorioPartido;
    private final RefereeRepository repositorioArbitro;
    private final RefereeService servicioArbitro;
    private final TennisSeeder tennisSeeder;

    private DependencyInjector() {
        this.repositorioUser = new UserRepositoryMap();
        this.servicioUser = new UserService(repositorioUser);
        this.repositorioPista = new CourtRepositoryMap();
        this.servicioPista = new CourtService(repositorioPista);
        this.repositorioPartido = new MatchRepositoryMap();
        this.servicioPartido = new MatchService(repositorioPartido, repositorioUser, repositorioPista);
        this.repositorioArbitro = new RefereeRepositoryMap();
        this.servicioArbitro = new RefereeService(repositorioArbitro);

        this.tennisSeeder = new TennisSeeder(repositorioUser, repositorioPista, repositorioPartido, repositorioArbitro);
        this.tennisSeeder.seed();

        this.vista = new View();
        this.commandLineInterface = new CommandLineInterface(vista);
        addCommands();
        this.handleError = new HandleError(commandLineInterface, vista);
    }

    public static DependencyInjector getInstace() {
        return instace;
    }

    public void run() {
        handleError.handlesErrors();
    }

    private void addCommands() {
        this.commandLineInterface.add(new Help(this.commandLineInterface));
        this.commandLineInterface.add(new Exit());
        addCommandsUser();
        addCommandsCourt();
        addCommandsMatch();
        addCommandsReferee();
    }

    private void addCommandsUser() {
        this.commandLineInterface.add(new CreateUser(this.servicioUser, this.vista));
        this.commandLineInterface.add(new DeleteUser(this.servicioUser, this.vista));
        this.commandLineInterface.add(new ListUser(this.servicioUser, this.vista));
        this.commandLineInterface.add(new Login(this.commandLineInterface, this.servicioUser));
        this.commandLineInterface.add(new Logout(this.commandLineInterface));
    }

    private void addCommandsCourt() {
        this.commandLineInterface.add(new CreateCourt(this.servicioPista, this.vista));
        this.commandLineInterface.add(new DeleteCourt(this.servicioPista, this.vista));
        this.commandLineInterface.add(new ListCourt(this.servicioPista, this.vista));
    }

    private void addCommandsMatch() {
        this.commandLineInterface.add(new CreateMatch(this.servicioPartido, this.vista));
        this.commandLineInterface.add(new ListMatch(this.servicioPartido, this.vista));
        this.commandLineInterface.add(new StartMatch(this.servicioPartido, this.vista));
        this.commandLineInterface.add(new ReadMatch(this.servicioPartido, this.vista));
        this.commandLineInterface.add(new ScoreMatch(this.servicioPartido, this.vista));
        this.commandLineInterface.add(new BrokenCourt(this.servicioPartido, this.vista));
    }

    private void addCommandsReferee() {
        this.commandLineInterface.add(new CreateReferee(this.servicioArbitro, this.vista));
        this.commandLineInterface.add(new DeleteReferee(this.servicioArbitro, this.vista));
        this.commandLineInterface.add(new ListReferee(this.servicioArbitro, this.vista));
        this.commandLineInterface.add(new LoginReferee(this.servicioArbitro, this.commandLineInterface));
    }

    public CommandLineInterface getCommandLineInterface() {
        return commandLineInterface;
    }

    public HandleError getHandleError() {
        return handleError;
    }

    public View getVista() {
        return vista;
    }

    public UserService getServicioUser() {
        return servicioUser;
    }

    public UserRepository getRepositorioUser() {
        return repositorioUser;
    }

    public CourtService getServicioPista() {
        return servicioPista;
    }

    public CourtRepository getRepositorioPista() {
        return repositorioPista;
    }

    public MatchRepository getRepositorioPartido() {
        return repositorioPartido;
    }

    public MatchService getServicioPartido() {
        return servicioPartido;
    }

    public RefereeRepository getRepositorioArbitro() {
        return repositorioArbitro;
    }

    public RefereeService getServicioArbitro() {
        return servicioArbitro;
    }

    public TennisSeeder getTennisSeeder() {
        return tennisSeeder;
    }
}
