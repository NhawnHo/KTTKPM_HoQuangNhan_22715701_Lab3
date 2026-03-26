package fit.se.filesystem;

public interface FileSystemItem {
    void display(String indent);
    String getName();
    long getSize();
}
