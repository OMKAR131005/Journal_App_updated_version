package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.service.JournalEntryService;
import net.engineeringdigest.journalApp.service.UserEntryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@RestController
    @RequestMapping("/journal")
    public class JournalEntryController {
     @Autowired
     private JournalEntryService journalService;
     @Autowired
     private UserEntryService userEntryService;


        @GetMapping
        public List<JournalEntry> getAllJournalOfUser() {
            Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
            String userName=authentication.getName();
            User user= userEntryService.findByUserName(userName);
            return user.getJournalEntryList();
        }


        @PostMapping
        @Transactional
        public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry) {
            Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
            String userName=authentication.getName();
           try {
               User user=userEntryService.findByUserName(userName);
               myEntry.setDate(LocalDateTime.now());
               journalService.saveEntry(myEntry);
              user.getJournalEntryList().add(myEntry);
              userEntryService.saveEntry(user);
               return new ResponseEntity<>(myEntry,HttpStatus.CREATED);


           }catch (Exception exception){

               System.out.println("here is omkar is occur"+exception);
               return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
           }
        }


        @GetMapping("id/{myid}")
        public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable String myid) {
            Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
            String userName=authentication.getName();
            User user=userEntryService.findByUserName(userName);
            List<JournalEntry>entries= user.getJournalEntryList().stream().filter(x->x.getId().equals(myid)).collect(Collectors.toList());
            if(!entries.isEmpty()){
                Optional<JournalEntry> jornalentri= Optional.ofNullable((journalService.findById(myid)));
                return new ResponseEntity<>(jornalentri.get(), HttpStatus.OK);
            }
            else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }


        @DeleteMapping("id/{myid}")
        public ResponseEntity<?> deleteJournalEntryById(@PathVariable String myid) {
            Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
            String userName=authentication.getName();
            User user=userEntryService.findByUserName(userName);
            List<JournalEntry>entries= user.getJournalEntryList().stream().filter(x->x.getId().equals(myid)).collect(Collectors.toList());
            if(!entries.isEmpty()){
                journalService.deleteById(myid,userName);
                return new ResponseEntity<>(Boolean.TRUE,HttpStatus.NO_CONTENT);
            }
            else {
              return new ResponseEntity<>(Boolean.TRUE,HttpStatus.NOT_FOUND);
            }
        }


        @PutMapping("/id/{userName}/{id}")
        public ResponseEntity<JournalEntry> updateById(@PathVariable String id, @RequestBody JournalEntry newEntry) {
            Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
            String userName=authentication.getName();
            User user=userEntryService.findByUserName(userName);
            List<JournalEntry>entries= user.getJournalEntryList().stream().filter(x->x.getId().equals(id)).collect(Collectors.toList());
            if(entries.isEmpty()){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            JournalEntry existingEntry = journalService.findById(id);
            user.getJournalEntryList().removeIf(x->x.getId().equals(id));
            if (existingEntry == null) {
                return ResponseEntity.notFound().build();
            }
            existingEntry.setContent(newEntry.getContent());
            existingEntry.setDate(newEntry.getDate());
            existingEntry.setTitle(newEntry.getTitle());
             journalService.saveEntry(existingEntry);
             user.getJournalEntryList().add(existingEntry);
             userEntryService.saveEntry(user);
           return new ResponseEntity<>(existingEntry,HttpStatus.OK);
        }

    }


