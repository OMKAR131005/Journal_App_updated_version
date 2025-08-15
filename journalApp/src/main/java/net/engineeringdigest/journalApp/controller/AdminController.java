package net.engineeringdigest.journalApp.controller;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.service.UserEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("Admin")
public class AdminController {
    @Autowired
   private UserEntryService userEntryService;

    @GetMapping("getAllAdmin")
    public ResponseEntity <List<User>> getAllAdmin(){
        if(userEntryService.getAll()!=null){
            return new ResponseEntity<>( userEntryService.getAll(), HttpStatus.OK);
        }
        return new ResponseEntity<>(  HttpStatus.NOT_FOUND);
    }

    @PostMapping("create-Admin")
    public ResponseEntity<?> createAdmin(@RequestBody User user){
        user.setRoles(Arrays.asList("Admin"));
        userEntryService.saveEntry(user);
        return new  ResponseEntity<>(HttpStatus.CREATED);
    }
}
