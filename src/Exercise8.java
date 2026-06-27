import java.util.*;
public class Exercise8 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the mobile number:");
		String str=sc.nextLine();
		StringBuffer sb=new StringBuffer("******");
		for(int i=6;i<str.length();i++) {
			sb.append(str.charAt(i));
		}
		System.out.println("Mask Mobile Number:"+sb);
	}

}
