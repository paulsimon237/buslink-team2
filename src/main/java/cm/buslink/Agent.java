package cm.buslink;

public class Agent {
    private final String username;
    private final String password;
    private final boolean active;

    public Agent(String username, String password, boolean active) {
        this.username = username;
        this.password = password;
        this.active = active;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean isActive() {
        return active;
    }

}