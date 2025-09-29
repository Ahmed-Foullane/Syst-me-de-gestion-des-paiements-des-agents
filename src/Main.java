import config.AppConfig;
import view.responsable.ResponsibleMenu;

public class Main {
    public static void main(String[] args) {
        AppConfig.initialize();
//        DirecteurMenu.directeurMenu();
        ResponsibleMenu.responsibleMenu();
    }
}