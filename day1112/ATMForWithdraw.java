package day1112;
import java.util.*;

import javax.security.auth.login.AccountException;
abstract class Account{
	int accountId;
	String name;
	double balance;
	public Account(int accountId, String name, double balance) {
		this.accountId = accountId;
		this.name = name;
		this.balance = balance;
	}
	abstract public void withdraw(double amount);
	
	@Override
	public String toString() {
		return "Account Id = "+this.accountId+" , Name = "+this.name+" , "+this.balance;
	}
	
}
class AccountTest extends Account{
	public AccountTest(int accountId, String name, double balance) {
		super(accountId, name, balance);
	}
	public void withdraw(double amount) {
		if(amount>this.balance) {
			System.out.println("Amount is exceeding");
			return;
		}
		balance-=amount;
		System.out.println("Successfully withdraw");
	}
}

public class ATMForWithdraw {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Account ac=new AccountTest(1, "prashanth",100000.00);//achieve abstraction
		boolean check=true;
		while(check) {
			System.out.println("Enter your option\n1. WithdrawMoney\n2. account info");
			int n=sc.nextInt();
			switch(n) {
			case 1:System.out.println("Enter amount");
					ac.withdraw(sc.nextDouble());
					break;
			case 2:System.out.println(ac.toString());
					break;
			default:System.out.println("Invalid option");
			}
			System.out.println("Do you wanna continue y or n");
			check = (sc.next().charAt(0) == 'y') ? true : false;
		}
		System.out.println("Thankyou for visistedS");
		
		

	}

}
