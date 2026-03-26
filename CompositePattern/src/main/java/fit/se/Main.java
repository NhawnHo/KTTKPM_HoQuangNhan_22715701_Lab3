package fit.se;

import fit.se.filesystem.Directory;
import fit.se.filesystem.File;


public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   COMPOSITE PATTERN - File System");
        System.out.println("========================================\n");

        // Build tree structure
        Directory root = new Directory("root");

        Directory documents = new Directory("documents");
        documents.add(new File("report.pdf", 1024));
        documents.add(new File("notes.txt", 256));
        documents.add(new File("presentation.pptx", 4096));

        Directory work = new Directory("work");
        work.add(new File("project_plan.xlsx", 512));
        work.add(new File("meeting_notes.docx", 320));

        Directory personal = new Directory("personal");
        personal.add(new File("diary.txt", 128));
        personal.add(new File("budget.xlsx", 640));

        documents.add(work);
        documents.add(personal);

        Directory images = new Directory("images");
        images.add(new File("photo_1.png", 2048));
        images.add(new File("photo_2.jpg", 1536));
        images.add(new File("logo.svg", 256));

        Directory videos = new Directory("videos");
        videos.add(new File("demo.mp4", 102400));
        videos.add(new File("tutorial.mov", 51200));

        root.add(documents);
        root.add(images);
        root.add(videos);
        root.add(new File("readme.md", 512));

        // Display the entire tree
        System.out.println("File system structure:\n");
        root.display("");

        System.out.println("\n--- Summary ---");
        System.out.println("Total size: " + root.getSize() + " bytes");
        System.out.println("Documents size: " + documents.getSize() + " bytes");
        System.out.println("Images size: " + images.getSize() + " bytes");
        System.out.println("Videos size: " + videos.getSize() + " bytes");
    }
}
