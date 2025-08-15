package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.repository.UserRepository;
import net.engineeringdigest.journalApp.service.UserDetailsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

//instead of using @beforeEach to initize we can use this and that Initmocks has deprecated
@ExtendWith(MockitoExtension.class)
public class UserDetailServiceImplTest {
  @InjectMocks
     private UserDetailsServiceImpl userDetailService;

//@BeforeEach
//        void set(){
//    MockitoAnnotations.initMocks(this);
//        }

    @Mock
    private UserRepository userRepository;
    @Test
     void loadDetailsServiceTest(){
         when(userRepository.findByUserName(ArgumentMatchers.anyString())).
                 thenReturn(User.builder().userName("ram").password("iwkmdiqo122332#@@_-0").
                         roles(new ArrayList<>()).build());
        UserDetails user= userDetailService.loadUserByUsername("ram");
        assertNotNull(user);
    }
}
