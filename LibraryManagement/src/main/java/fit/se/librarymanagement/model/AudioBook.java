package fit.se.librarymanagement.model;


import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("AUDIO")
@Data
@EqualsAndHashCode(callSuper = true)
public class AudioBook extends Book {
    private int duration; // in minutes

    public AudioBook(Long id, String title, String author, String genre, int duration) {
        super(id, title, author, genre); // Gọi constructor của class cha
        this.duration = duration;
    }

    @Override
    public String getType() {
        return "Audio Book";
    }
}
