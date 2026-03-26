package fit.se;

import fit.se.observer.Investor;
import fit.se.observer.ProjectTracker;
import fit.se.observer.StockMarket;
import fit.se.observer.TeamMember;

public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   OBSERVER PATTERN ");
        System.out.println("========================================\n");

        // Case 1: Stock Market
        System.out.println("Case 1: Stock Market\n");

        StockMarket vnm = new StockMarket("VNM", 75.5);
        StockMarket fpt = new StockMarket("FPT", 120.0);

        Investor investorA = new Investor("Nguyen Van A");
        Investor investorB = new Investor("Tran Thi B");
        Investor investorC = new Investor("Le Van C");

        // A và B theo dõi VNM; B và C theo dõi FPT
        vnm.subscribe(investorA);
        vnm.subscribe(investorB);
        fpt.subscribe(investorB);
        fpt.subscribe(investorC);

        vnm.setPrice(78.0);
        vnm.setPrice(71.3);
        fpt.setPrice(125.5);

        // A huỷ theo dõi VNM
        System.out.println("\nSystem: Investor A unsubscribes from VNM");
        vnm.unsubscribe(investorA);
        vnm.setPrice(69.0);

        // Case 2: Project Tracker
        System.out.println("\n\nCase 2: Project Task Manager ---\n");

        ProjectTracker project = new ProjectTracker("Mobile App v2.0");

        TeamMember alice = new TeamMember("Alice", "Developer");
        TeamMember bob   = new TeamMember("Bob",   "QA");
        TeamMember carol = new TeamMember("Carol", "Designer");

        project.subscribe(alice);
        project.subscribe(bob);
        project.subscribe(carol);

        project.addTask("Design Login Screen");
        project.updateTaskStatus("Design Login Screen", "IN PROGRESS");
        project.updateTaskStatus("Design Login Screen", "DONE");
        project.addTask("Implement Auth API");
        project.updateTaskStatus("Implement Auth API", "IN PROGRESS");

        // Bob rời project
        System.out.println("\n[System] Bob leaves the project");
        project.unsubscribe(bob);
        project.updateTaskStatus("Implement Auth API", "DONE");

        System.out.println("\n========================================");
        System.out.println("   Observer Pattern demo complete!");
        System.out.println("========================================");
    }
}
