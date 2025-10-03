import Storage.Data;
import config.ApplicationInitializer;
import models.TypeAgent;
import view.agent.AgentMenu;
import view.auth.AuthMenu;
import view.directeur.DirecteurMenu;
import view.responsable.ResponsibleMenu;

public class Main {
    private static final  Data data = Data.getInstance();
    public static void main(String[] args) {
        ApplicationInitializer.initialize();
        AuthMenu.authMenu();
        if (data.getAgent().getTypeAgent().equals(TypeAgent.DIRECTEUR.getLabel())){
          DirecteurMenu.directeurMenu();
        }else if(data.getAgent().getTypeAgent().equals(TypeAgent.OUVRIER.getLabel()) || data.getAgent().getTypeAgent().equals(TypeAgent.STAGIAIRE.getLabel())) {
            AgentMenu.agentMenu();
        }else if (data.getAgent().getTypeAgent().equals(TypeAgent.RESPONSABLE_DEPARTEMENT.getLabel())){
           ResponsibleMenu.responsibleMenu();
        }
    }
}