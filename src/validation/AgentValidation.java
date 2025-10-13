package validation;

public class AgentValidation {

    public void validateEmail(String email){
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")){
            throw new IllegalArgumentException("email error enter a valid email");
        }
    }

    public void validatePassowrd(String password,int option){
        if (password.length() < 6){
            throw new IllegalArgumentException("password must be more then 6 characters");
        }
        if (!password.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]+$")){
            throw new IllegalArgumentException("password must container letters and numbers");
        }
    }

    public void validateOption(int option){
        if (option != 1 && option != 2){
            throw new IllegalArgumentException("invalid option enter 1 or 2");
        }
    }

}
