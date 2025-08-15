package net.engineeringdigest.journalApp.Service;


import net.engineeringdigest.journalApp.repository.UserRepository;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
public class UserServiceTest {
    @Autowired
    private UserRepository userRepository;

    @ParameterizedTest
    @CsvSource({
            "omkar",
            "om",
            "omu"
    })
    public void testFindByUserName(String userName){
        assertNotNull(userRepository.findByUserName(userName));
    }
    @ParameterizedTest
    @CsvSource({
            "1 ,2 ,3",
            "3,4,7",
            "9,2,11",
            "123,33,555"
    })
    public void addTest(int a,int b,int expected){
        assertEquals(expected,a+b);
    }

        @ParameterizedTest
        @ArgumentsSource(CustomArgumentsProvider.class)
        void testAddition(int a, int b, int expected) {
            assert a + b == expected;
        }

}
