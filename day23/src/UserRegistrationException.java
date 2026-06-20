package org;

public class UserRegistrationException extends Exception{
    public UserRegistrationException(String message) throws UserRegistrationException{
        super(message);
    }
}
