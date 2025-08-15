package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.Entity.CoonfigJournalAppEntity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigJournalAppRespository extends MongoRepository<CoonfigJournalAppEntity, ObjectId> {
}
