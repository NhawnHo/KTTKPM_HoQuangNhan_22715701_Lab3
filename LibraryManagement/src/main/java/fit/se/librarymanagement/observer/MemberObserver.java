package fit.se.librarymanagement.observer;

import org.springframework.stereotype.Component;

@Component
public class MemberObserver implements Observer {
    @Override
    public void update(String message) {
        System.out.println("[Member Notification] " + message);
    }
}