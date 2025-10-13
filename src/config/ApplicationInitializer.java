package config;

import DAO.IAgentDao;
import DAO.IDepartementDao;
import DAO.IPaiementDao;
import DAO.impl.AgentDaoImpl;
import DAO.impl.DepartementDaoImpl;
import DAO.impl.PaiementDaoImpl;
import Service.AgentService;
import Service.AuthService;
import Service.DepartementService;
import Service.PaiementService;
import Storage.Data;
import controller.AgentController;
import controller.AuthController;
import controller.DepartementController;
import controller.PaiementController;
import java.sql.Connection;
import repository.IAgentRepository;
import repository.IAuthRepository;
import repository.IDepartementRepository;
import repository.IPaiementRepository;
import repository.impl.AgentRepositoryImpl;
import repository.impl.AuthRepositoryImpl;
import repository.impl.DepartementRepositoryImpl;
import utils.DbConnection;

public class ApplicationInitializer {
    private static Connection connection;

    private static Data data;
    private static IAgentDao agentDao;
    private static IDepartementDao departementDao;
    private static IPaiementDao paiementDao;
    private static IAgentRepository agentRepository;
    private static IDepartementRepository departementRepository;
    private static IPaiementRepository paiementRepository;
    private static IAuthRepository authRepository;


    // service
    private static DepartementService departementService;
    private static AgentService agentService;
    private static PaiementService paiementService;
    private static AuthService authService;

    // controllers
    private static AgentController agentController;
    private static DepartementController departementController;
    private static PaiementController paiementController;
    private static AuthController authController;

    public static void initialize() {
        if (agentController != null && departementController != null) {
            return;
        }
        connection = DbConnection.getConnection();
        // department
        departementDao = new DepartementDaoImpl(connection);
        departementRepository = new DepartementRepositoryImpl(connection);

        // Agent
        agentDao = new AgentDaoImpl(connection);
        agentRepository = new AgentRepositoryImpl(connection);
        departementService = new DepartementService(departementDao, departementRepository, agentDao, agentRepository);

        // paiement
        paiementDao = new PaiementDaoImpl(connection);
        paiementRepository = new repository.impl.PaiementRepositoryImpl(connection);
        paiementService = new PaiementService(paiementDao, paiementRepository, agentService);
        agentService = new AgentService(agentDao, departementService, agentRepository, paiementService);

        // auth
        authRepository = new AuthRepositoryImpl(connection);
        authService = new AuthService(authRepository);
        authController = new AuthController(authService);

        data = Data.getInstance();

        // controllers
        agentController = new AgentController(agentService, departementService, data);
        departementController = new DepartementController(departementService);
        paiementController = new PaiementController(paiementService, data);


    }

    public static AgentController getAgentController() {
        if (agentController == null) {
            initialize();
        }
        return agentController;
    }
    public static DepartementController getDepartementController() {
        if (departementController == null) {
            initialize();
        }
        return departementController;
    }
    public static PaiementController getPaiementController(){
        if (paiementController == null ){
            initialize();
        }
        return paiementController;
    }

    public static AuthController getAuthController(){
        if (authController == null){
            initialize();
        }
        return authController;
    }

}


