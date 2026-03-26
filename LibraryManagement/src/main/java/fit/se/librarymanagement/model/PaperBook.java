package fit.se.librarymanagement.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PAPER")
@Data
@EqualsAndHashCode(callSuper = true)
public class PaperBook extends Book {
    private int pages;

    public PaperBook(Long id, String title, String author, String genre, int pages) {
        super(id, title, author, genre); // Gọi constructor của class cha
        this.pages = pages;
    }

    @Override
    public String getType() {
        return "Paper Book";
    }
}