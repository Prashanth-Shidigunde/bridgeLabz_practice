package org;

public class UserRegitration1 {
ValidateUser firstName=name->{
    if(name.matches("^[A-Z][a-zA-Z]{2,}$")){
        return true;
    }
    throw new UserRegistrationException("Invalid First Name");
};
ValidateUser lastName = name ->{
    if(name.matches("^[A-Z][a-z]{2,}")){
        return true;
    }
    throw new UserRegistrationException("Invalid Last Name");
};
ValidateUser email = email->{
    if(email.matches("^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)?@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$")) return true;
    throw new UserRegistrationException("Invalid Email");
};
ValidateUser phone=mobile->{
    if(mobile.matches("^[0-9]{2}\\s[0-9]{10}$")){
        return true;
    }
    throw new UserRegistrationException("Invalid Phone Number");
};
    ValidateUser pwd=pwd->{
        if(pwd.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[!!@#$%^&*-+]).{8,}$")){
            return true;
        }
        throw new UserRegistrationException("Invalid Password");
    };

}
