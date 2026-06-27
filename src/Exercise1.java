import java.util.*;
public class Exercise1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of Employees:");
		int n=sc.nextInt();
		int[] sal=new int[n];
		System.out.println("Enter the salaries:");
		for(int i=0;i<n;i++) {
			sal[i]=sc.nextInt();
		}
		int max=0;
		int min=Integer.MAX_VALUE;
		int total=0;
		for(int i=0;i<n;i++) {
			if(sal[i]>max) {
				max=sal[i];
			}
			if(sal[i]<min) {
				min=sal[i];
			}
			total+=sal[i];
		}
		int avg=total/n;
		int count=0;
		for(int i=0;i<n;i++) {
			if(sal[i]>avg) {
				count++;
			}
		}
		System.out.println("Highest Salary:"+ max);
		System.out.println("Lowest Salary:"+ min);
		System.out.println("Average Salary:"+avg);
		System.out.println("No of Employees above avg:"+count);
	}

}
