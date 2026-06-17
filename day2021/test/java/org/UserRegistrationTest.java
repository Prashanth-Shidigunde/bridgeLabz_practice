package org;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class UserRegistrationTest {
    private UserRegistration user;

    @BeforeEach
    void setUp() {
        user = new UserRegistration();
    }

    @Test
    void givenValidFirstName_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.validateFirstName("Prashanth"));
    }
    @Test
    void givenInvalidFirstName_ShouldReturnFalse()  throws UserRegistrationException{
        UserRegistrationException exception=assertThrows(UserRegistrationException.class,()->user.validateFirstName("prashanth"));
        assertEquals("Invalid First Name",exception.getMessage());
    }
    @Test
    void givenValidLastName_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.validateLastName("Kumar"));
    }

    @Test
    void givenInvalidLastName_ShouldReturnFalse() throws UserRegistrationException {
        UserRegistrationException exception = assertThrows(UserRegistrationException.class, () -> user.validateLastName("kumar"));
        assertEquals("Invalid Last Name",exception.getMessage());
    }
    @Test
    void givenValidEmail_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.validateEmail("abc.xyz@bl.co.in"));
    }

    @Test
    void givenInvalidEmail_ShouldReturnFalse()  throws UserRegistrationException {
        UserRegistrationException exception = assertThrows(UserRegistrationException.class, () -> user.validateEmail("abc.xyz@.cl"));
        assertEquals("Invalid Email",exception.getMessage());
    }
    @Test
    void givenValidMobile_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.validateMobile("91 9919819801"));
    }

    @Test
    void givenInvalidMobile_ShouldReturnFalse()  throws UserRegistrationException{
        UserRegistrationException exception = assertThrows(UserRegistrationException.class, () -> user.validateMobile("987456"));
        assertEquals("Invalid Phone number",exception.getMessage());
    }
    @Test
    void givenValidPassword_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.validatePassword("Password1@"));
    }

    @Test
    void givenInvalidPassword_ShouldReturnFalse()  throws UserRegistrationException{
        UserRegistrationException exception = assertThrows(UserRegistrationException.class, () -> user.validatePassword("kumar"));
        assertEquals("Invalid Password",exception.getMessage());
    }
    @ParameterizedTest
    @ValueSource(strings = {
            "abc@yahoo.com",
            "abc-100@yahoo.com",
            "abc.100@yahoo.com",
            "abc111@abc.com",
            "abc@gmail.com.com"
    })
    void givenValidEmails_ShouldReturnTrue(String email)  throws UserRegistrationException{
        assertTrue(user.validateEmail(email));
    }
    @ParameterizedTest
    @ValueSource(strings = {
            "abc",
            "abc@.com",
            ".abc@abc.com",
            "abc@abc@gmail.com"
    })
    void givenInvalidEmails_ShouldReturnFalse(String email)  throws UserRegistrationException{
        UserRegistrationException exception = assertThrows(UserRegistrationException.class, () -> user.validateLastName("kumar"));
        assertEquals("Invalid Last Name",exception.getMessage());
    }
//    @ParameterizedTest
//    @CsvSource({
//            "abc@yahoo.com, true",
//            "abc-100@yahoo.com, true",
//            "abc.100@yahoo.com, true",
//            "abc111@abc.com, true",
//            "abc@gmail.com.com, true",
//            "abc, false",
//            "abc@.com, false",
//            ".abc@abc.com, false",
//            "abc@abc@gmail.com, false"
//    })
//    void givenEmail_WhenValidated_ShouldReturnExpectedResult(
//            String email,
//            boolean expected)  throws UserRegistrationException{
//
//        assertEquals(
//                expected,
//                user.validateEmail(esmail));
//    }


}