package net.engineeringdigest.journalApp.Entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "config_journal_app")
@Data

public class CoonfigJournalAppEntity {
    private String key;
    private String value;
}
