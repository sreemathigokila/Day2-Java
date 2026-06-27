import java.util.Scanner;

public class EmployeeMain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter id:");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter name:");
		String name=sc.nextLine();
		System.out.println("Enter dept:");
		String dept=sc.nextLine();
		System.out.println("Enter sal:");
		double sal=sc.nextDouble();
		Employee e=new Employee(id,name,dept,sal);
		e.displayEmployee();
	}

}
