package net.engineeringdigest.journalApp.Cache;

import net.engineeringdigest.journalApp.Entity.CoonfigJournalAppEntity;
import net.engineeringdigest.journalApp.repository.ConfigJournalAppRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class AppCache {
    public Map<String, String> appCache = new HashMap<>();

    @Autowired
    private ConfigJournalAppRespository configJournalAppRespository;


    @PostConstruct
    public void init() {
        List<CoonfigJournalAppEntity> all = configJournalAppRespository.findAll();
        for (CoonfigJournalAppEntity configJournal : all) {
            appCache.put(configJournal.getKey(), configJournal.getValue());

        }
    }
}
