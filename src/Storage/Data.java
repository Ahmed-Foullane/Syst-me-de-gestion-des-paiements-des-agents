package Storage;

import models.Agent;

import java.util.List;

public class Data {
     public static Data instance;
     Agent agent;
    private Data(){}

    public static Data getInstance(){
        if (instance == null){
            return instance = new Data();
        }
        return instance;
    }

    public Agent getAgent() {
        return agent;
    }

    public void setAgent(Agent agent) {
        this.agent = agent;
    }
}
