package fit.se.observer;

import java.util.ArrayList;
import java.util.List;

public class ProjectTracker implements Subject {
    private String projectName;
    private List<Observer> observers = new ArrayList<>();

    public ProjectTracker(String projectName) {
        this.projectName = projectName;
        System.out.println("ProjectTracker: Project created: " + projectName);
    }

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String event, Object data) {
        for (Observer o : observers) {
            o.update(event, data);
        }
    }

    public void updateTaskStatus(String taskName, String status) {
        System.out.println("\nProjectTracker - " + projectName + ": Task '" + taskName + "' → " + status);
        notifyObservers("TASK_UPDATED", "'" + taskName + "' changed to [" + status + "]");
    }

    public void addTask(String taskName) {
        System.out.println("\nProjectTracker - " + projectName + ": New task added: " + taskName);
        notifyObservers("TASK_ADDED", "New task: '" + taskName + "'");
    }
}
