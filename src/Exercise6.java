import java.util.*;
public class Exercise6 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the email:");
		String email=sc.nextLine();
		String com="@company.com";
		if(email.contains(com)) {
			System.out.println("Valid Company Email");
		}else {
			System.out.println("Invalid Company Email");
		}
	}

}
