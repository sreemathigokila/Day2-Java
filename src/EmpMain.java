import java.util.Scanner;

public class EmpMain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name:");
		String name=sc.nextLine();
		System.out.println("Enter age:");
		int age=sc.nextInt();
		System.out.println("Enter id:");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter dept:");
		String dept=sc.nextLine();
		Emp e=new Emp(name,age,id,dept);
		e.display();
	}

}
