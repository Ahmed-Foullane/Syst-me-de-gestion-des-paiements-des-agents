package config;

import DAO.IAgentDao;
import DAO.IDepartementDao;
import DAO.impl.AgentDaoImpl;
import DAO.impl.DepartementDaoImpl;
import Service.AgentService;
import Service.DepartementService;
import controller.AgentController;
import controller.DepartementController;
import java.sql.Connection;
import repository.IAgentRepository;
import repository.IDepartementRepository;
import repository.impl.AgentRepositoryImpl;
import repository.impl.DepartementRepositoryImpl;
import utils.DbConnection;

public class AppConfig {
    private static Connection connection;

    private static IAgentDao agentDao;
    private static IDepartementDao departementDao;
    private static IAgentRepository agentRepository;
    private static IDepartementRepository departementRepository;

    private static DepartementService departementService;
    private static AgentService agentService;

    private static AgentController agentController;
    private static DepartementController departementController;

    public static synchronized void initialize() {
        if (agentController != null && departementController != null) {
            return;
        }
        connection = DbConnection.getConnection();

        departementDao = new DepartementDaoImpl(connection);
        departementRepository = new DepartementRepositoryImpl(connection);
        departementService = new DepartementService(departementDao, departementRepository);

        agentDao = new AgentDaoImpl(connection);
        agentRepository = new AgentRepositoryImpl(connection);
        agentService = new AgentService(agentDao, departementService, agentRepository);

        agentController = new AgentController(agentService, departementService);
        departementController = new DepartementController(departementService);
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
}


