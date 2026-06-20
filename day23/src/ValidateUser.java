package org;
@FunctionalInterface
public interface ValidateUser {
    boolean validate(String s) throws UserRegistrationException;
}
