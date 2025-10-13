package Service;

import models.Agent;
import repository.IAuthRepository;

import java.util.Optional;

public class AuthService {
    private final IAuthRepository authRepository;
    public AuthService(IAuthRepository authRepository){
        this.authRepository = authRepository;
    }

    public void login(String email, String password) throws Exception {
        Optional<Agent> agentOpt = authRepository.loginIn(email, password);
        if (agentOpt.isPresent()) {
            Agent agent = agentOpt.get();
            System.out.println("Login successful");
        } else {
            throw new Exception("Invalid email or password.");
        }
    }


}
