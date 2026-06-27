public class Employee {
	private int employeeId;
	private String employeeName;
	private String department;
	private double salary;
	Employee(int employeeId,String employeeName,String department,double salary){
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.department=department;
		this.salary=salary;
	}
	void displayEmployee() {
		System.out.println("Employee details:");
		System.out.println("Employee ID:"+this.employeeId);
		System.out.println("Employee Name:"+this.employeeName);
		System.out.println("Department:"+this.department);
		System.out.println("Salary:"+this.salary);
	}
}
