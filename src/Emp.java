class Emp extends Person{
	int empId;
	String dept;
	Emp(String name,int age,int empId,String dept){
		super();
		this.name=name;
		this.age=age;
		this.empId=empId;
		this.dept=dept;
	}
	void display() {
		System.out.println("Name:"+this.name);
		System.out.println("Age:"+this.age);
		System.out.println("Employee ID:"+this.empId);
		System.out.println("Department:"+this.dept);
	}
}