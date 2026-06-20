package org;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class UserRegitration1Test {
    private UserRegitration1 user;

    @BeforeEach
    void setUp() {
        user = new UserRegitration1();
    }

    @Test
    void givenValidFirstName_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.firstName.validate("Prashanth"));
    }
    @Test
    void givenInvalidFirstName_ShouldReturnFalse()  throws UserRegistrationException{
        UserRegistrationException exception=assertThrows(UserRegistrationException.class,()->user.firstName.validate("prashanth"));
        assertEquals("Invalid First Name",exception.getMessage());
    }
    @Test
    void givenValidLastName_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.lastName.validate("Kumar"));
    }
//
    @Test
    void givenInvalidLastName_ShouldReturnFalse() throws UserRegistrationException {
        UserRegistrationException exception = assertThrows(UserRegistrationException.class, () -> user.lastName.validate("kumar"));
        assertEquals("Invalid Last Name",exception.getMessage());
    }
    @Test
    void givenValidEmail_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.email.validate("abc.xyz@bl.co.in"));
    }

    @Test
    void givenInvalidEmail_ShouldReturnFalse()  throws UserRegistrationException {
        UserRegistrationException exception = assertThrows(UserRegistrationException.class, () -> user.email.validate("abc.xyz@.cl"));
        assertEquals("Invalid Email",exception.getMessage());
    }
    @Test
    void givenValidMobile_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.phone.validate("91 9919819801"));
    }
//
    @Test
    void givenInvalidMobile_ShouldReturnFalse()  throws UserRegistrationException{
        UserRegistrationException exception = assertThrows(UserRegistrationException.class, () -> user.phone.validate("987456"));
        assertEquals("Invalid Phone Number",exception.getMessage());
    }
    @Test
    void givenValidPassword_ShouldReturnTrue()  throws UserRegistrationException{
        assertTrue(user.pwd.validate("Password1@"));
    }
//
    @Test
    void givenInvalidPassword_ShouldReturnFalse()  throws UserRegistrationException{
        UserRegistrationException exception = assertThrows(UserRegistrationException.class, () -> user.pwd.validate("kumar"));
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
        assertTrue(user.email.validate(email));
    }
}