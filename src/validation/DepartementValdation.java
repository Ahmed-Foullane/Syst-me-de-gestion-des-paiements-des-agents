package validation;

public class DepartementValdation {

    public static void validateName(String nom) {
        if (nom == null) {
            throw new IllegalArgumentException("Name must not be null");
        }
        if (nom.matches("\\d+")) {
            throw new IllegalArgumentException("Name must not be a number");
        }
        if (nom.matches(".*\\d.*")) {
            throw new IllegalArgumentException("Name must not contain numbers");
        }
        String cleanedNom = nom.trim();
        if (cleanedNom.isEmpty()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        if (cleanedNom.length() > 50) {
            throw new IllegalArgumentException("Name must be less then 50 characters");
        }
        if (cleanedNom.length() < 3 ){
            throw new IllegalArgumentException("name must be more then 3 characters");
        }

    }
}
