package day19;
//UC-1: As a User need to enter a valid First Name - First name starts with Cap and has minimum 3 characters
//UC-2: As a User need to enter a valid Last Name - Last name starts with Cap and has minimum 3 characters
//UC-3: As a User need to enter a valid email - E.g. abc.xyz@bl.co.in - Email has 3 mandatory parts (abc, bl & co) and 2 optional (xyz & in) with precise @ and . positions
//UC-4:As a User need to follow pre-defined Mobile Format - E.g. 91 9919819801 - Country code follow by space and 10 digit number
import java.util.*;

public class UserReg {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter  first and last name");
		String firstName=sc.next();
		String lastName=sc.next();
		System.out.println("Enter Email");
		String email=sc.next();
		sc.nextLine();
		System.out.println("Enter phone number  followed by CountryCode");
		String phNo = sc.nextLine();
		if(firstName.matches("^[A-Z].{3,}") && lastName.matches("[A-Z].{3,}$")) {
			System.out.println(" Name is Valid");
		}
		else {
			System.out.println("Name is Not Valid");
		}
		String emailP="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[A-Za-z]{2,}$";
		if(email.matches(emailP)) {
			System.out.println("Email is valid");
		}else {
			System.out.println("Email is not valid");
		}
		String phNocheck="^\\d{2}\\s\\d{10}";
		if(phNo.matches(phNocheck)) {
			System.out.println("Phone Number is valid");
		}
		else {
			System.out.println("Phone number is not valid");
		}
	}

}
