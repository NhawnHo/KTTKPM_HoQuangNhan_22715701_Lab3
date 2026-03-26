package fit.se.librarymanagement.observer;

import org.springframework.stereotype.Component;

@Component
public class StaffObserver implements Observer {
    @Override
    public void update(String message) {
        System.out.println("[Staff Notification] " + message);
    }
}