package repository;

import models.Agent;

import java.util.Optional;

public interface IAuthRepository {
    Optional<Agent> loginIn(String email, String password);
}