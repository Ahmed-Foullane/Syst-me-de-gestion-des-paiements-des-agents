package repository.impl;

import Storage.Data;
import models.Agent;
import models.Departement;
import models.TypeAgent;
import repository.IDepartementRepository;
import repository.IAuthRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class AuthRepositoryImpl implements IAuthRepository {
    private final Data data = Data.getInstance();
    private final Connection connection;
    private IDepartementRepository departementRepository;


    public AuthRepositoryImpl(Connection connection) {
        this.connection = connection;
        departementRepository = new DepartementRepositoryImpl(connection);
    }

    @Override
    public Optional<Agent> loginIn(String email, String password) {
        String query = "SELECT * FROM Agent WHERE email = ? AND motDepasse = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, email);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    TypeAgent typeAgent = switch (rs.getString("typeAgent")) {
                        case "DIRECTEUR" -> TypeAgent.DIRECTEUR;
                        case "RESPONSABLE_DEPARTEMENT" -> TypeAgent.RESPONSABLE_DEPARTEMENT;
                        case "OUVRIER" -> TypeAgent.OUVRIER;
                        default -> TypeAgent.STAGIAIRE;
                    };

                    Optional<Departement> dp = departementRepository.findById(rs.getInt("idDepartement"));

                    Agent agent = dp.map(departement ->
                            {
                                try {
                                    Agent ag = new Agent( rs.getString("nom"),
                                            rs.getString("prenom"),
                                            rs.getString("email"),
                                            rs.getString("motDepasse"), // must match DB column
                                            rs.getInt("idAgent"),
                                            typeAgent,
                                            departement);
                                    data.setAgent(ag);
                                    return ag;
                                } catch (SQLException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                    ).orElseGet(() -> {
                        try {
                            Agent ag = new Agent( rs.getString("nom"),
                                    rs.getString("prenom"),
                                    rs.getString("email"),
                                    rs.getString("motDepasse"), // must match DB column
                                    rs.getInt("idAgent"),
                                    typeAgent);
                            data.setAgent(ag);
                            return ag;
                        } catch (SQLException e) {
                            throw new RuntimeException(e);
                        }
                    });

                    return Optional.of(agent);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error during login: " + e.getMessage(), e);
        }

        return Optional.empty();
    }

}
