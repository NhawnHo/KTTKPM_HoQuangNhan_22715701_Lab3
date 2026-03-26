package fit.se.observer;

public class TeamMember implements Observer {
    private String name;
    private String role;

    public TeamMember(String name, String role) {
        this.name = name;
        this.role = role;
    }

    @Override
    public void update(String event, Object data) {
        System.out.println("   TeamMember - " + name + " (" + role + "): " + event + ": " + data);
    }
}
