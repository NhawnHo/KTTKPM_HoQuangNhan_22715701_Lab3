package fit.se.librarymanagement.model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("EBOOK")
@Data
@EqualsAndHashCode(callSuper = true)
public class EBook extends Book {
    private long fileSize; // in MB

    public EBook(Long id, String title, String author, String genre, long fileSize) {
        super(id, title, author, genre); // Gọi constructor của class cha
        this.fileSize = fileSize;
    }

    @Override
    public String getType() {
        return "E-Book";
    }
}
