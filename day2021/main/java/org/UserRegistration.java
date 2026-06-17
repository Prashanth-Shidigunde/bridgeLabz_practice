package org;

import java.util.regex.Pattern;

public class UserRegistration {

    public boolean validateFirstName(String firstName) throws UserRegistrationException{
         if(firstName.matches(
                "^[A-Z][a-zA-Z]{2,}$")){
             return true;
         }
         throw new UserRegistrationException("Invalid First Name");
    }

    public boolean validateLastName(String lastName) throws UserRegistrationException{
        if(lastName.matches(
                "^[A-Z][a-zA-Z]{2,}$")){
            return true;
        }
        throw new UserRegistrationException("Invalid Last Name");
    }

    public boolean validateEmail(String email) throws UserRegistrationException {
        if(email.matches(
                "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)?@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$")){
            return true;
        }
        throw new UserRegistrationException("Invalid Email");
    }

    public boolean validateMobile(String mobile) throws UserRegistrationException {
        if(mobile.matches(
                "^[0-9]{2}\\s[0-9]{10}$")){
            return true;
        }
        throw new UserRegistrationException("Invalid Phone number");
    }

    public boolean validatePassword(String password) throws UserRegistrationException {
        if(password.matches(
                "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!])(?!(.*[@#$%^&+=!].*[@#$%^&+=!])).{8,}$")){
            return true;
        }
        throw new UserRegistrationException("Invalid Password");
    }
}