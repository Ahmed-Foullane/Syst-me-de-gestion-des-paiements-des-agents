package controller;

import Service.AuthService;

public class AuthController {
    private final AuthService authService;
    public AuthController (AuthService authService){
        this.authService = authService;
    }

    public String login(String email, String password){
        try {
            authService.login(email, password);
            return "";
        }catch (Exception e){
            return e.getMessage();
        }
    }
}
