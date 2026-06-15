package day19;
import java.util.*;

public class EmailValid {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Email");
		String email=sc.next();
		String emailP="^(?!.*\\.@)(?!.*\\.\\.)[a-zA-Z0-9][a-zA-Z0-9._%+-]+()@[a-zA-Z0-9-]+\\.[A-Za-z.]{2,}$";
		if(email.matches(emailP)) {
			System.out.println("Email is valid");
		}else {
			System.out.println("Email is not valid");
		}

	}

}
