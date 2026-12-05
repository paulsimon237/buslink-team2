package cm.buslink;

import java.util.HashMap;
import java.util.Map;

public class AgentAuthenticator {
    private final Map<String, Agent> agents = new HashMap<>();

    public void register(Agent agent) {
       agents.put(agent.getUsername(), agent);
    }

    // Implementation for agent authentication
    public boolean authenticate(String username, String password) {
        Agent agent = agents.get(username);
        if (agent == null || !agent.isActive()) {
            return false;
        }
        return agent.getPassword().equals(password);
    }
}