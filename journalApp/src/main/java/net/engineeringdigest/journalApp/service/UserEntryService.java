package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.repository.JournalEntryRespository;
import net.engineeringdigest.journalApp.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.io.ObjectInput;
import java.util.Arrays;
import java.util.List;

@Component
public class UserEntryService {
    @Autowired
    private UserRepository userRepository;
      private static final PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();

    public void saveNewEntry(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER"));
        userRepository.save(user);
    }
    public void saveEntry(User user){
        userRepository.save(user);
    }
    public List<User> getAll(){
        return userRepository.findAll();
    }
    public User findById(ObjectId id){
        return userRepository.findById(id) .orElse (null);
    }
    public void deleteById(ObjectId id){
        userRepository.deleteById(id) ;

    }
    public User findByUserName(String userName){
        return userRepository.findByUserName(userName);
    }
}
