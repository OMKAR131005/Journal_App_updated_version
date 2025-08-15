package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.service.UserEntryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicController {
    private final static Logger logger= LoggerFactory.getLogger(PublicController.class);

    @Autowired
    private UserEntryService userEntryService;
    @PostMapping("create-user")
    public User createUser(@RequestBody User user){
        try {

            userEntryService.saveNewEntry(user);
        }catch (Exception e){
            logger.info("spring boot is my jann");
        }
        return user;
    }
}
