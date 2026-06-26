package day19;

import java.util.Scanner;

/*Password generation
 *UC5 :As a User need to follow pre-defined
	Password rules.
	Rule1 – minimum 8
	Characters - NOTE – All rules must be passed
 *UC6 :Rule2 – Should have at least 1 Upper Case - NOTE – All rules must be passed
 *UC7 :Rule3 – Shouldhave at least 1 numeric number in the password - NOTE – All rules must be passed 
 *UC8 :Rule4 – Has exactly 1 Special Character - NOTE – All rules must be passed 
 * 
 * 
 * 
 * 
 * */

public class UserReg1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Password");
		String pwd=sc.nextLine();
		String pCheck="^(?=.*[A-Z])(?=.*[0-8])(?=.*[!@#$%&_-]).{8,}$";
		if(pwd.matches(pCheck)) {
			System.out.println("password is Valid");
		}
		else {
			System.out.println("password in not valid");
		}
	}
}
