package net.engineeringdigest.journalApp.controller;


import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.Entity.WeatherResponse;
import net.engineeringdigest.journalApp.repository.JournalEntryRespository;
import net.engineeringdigest.journalApp.repository.UserRepository;
import net.engineeringdigest.journalApp.service.JournalEntryService;
import net.engineeringdigest.journalApp.service.UserEntryService;
import net.engineeringdigest.journalApp.service.WeatherService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserEntryService userEntryService;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WeatherService weatherService;

    @GetMapping
    public List<User> getAllUser(){
        return userEntryService.getAll();
    }
//    @PostMapping
//    public void createUser(@RequestBody User user){
//        userEntryService.saveEntry(user);
//    }
    @PutMapping
    public ResponseEntity<?>updateUser(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User userInDb=userEntryService.findByUserName(authentication.getName());
        if(userInDb!=null){
            userInDb.setPassword(user.getPassword());
            userInDb.setUserName(user.getUserName());
            userEntryService.saveNewEntry(userInDb);
        }
       return new ResponseEntity<>(userInDb,HttpStatus.NO_CONTENT);
    }
    @DeleteMapping
    public ResponseEntity<?> deleteuser(){
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
     userRepository.deleteByUserName(authentication.getName());
     return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("greet")
    public ResponseEntity<?> greet(){
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse=weatherService.getWeather("Sawali");
        String a="";
        if(weatherResponse!=null){
            a="weather feel like "+weatherResponse.getCurrent().feelslike +"\n"+"and tempeartur is "+weatherResponse.getCurrent().temperature ;
        }
        return new ResponseEntity<>("hi good morning"+authentication.getName()+a,HttpStatus.OK);
    }
}
