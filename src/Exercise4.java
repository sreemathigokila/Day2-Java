import java.util.*;
public class Exercise4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no rows:");
		int n=sc.nextInt();
		System.out.println("Enter no cols:");
		int m=sc.nextInt();
		int[][] mark=new int[n][m];
		for(int i=0;i<n;i++) {
			System.out.println("Enter the marks for Student "+i+":");
			for(int j=0;j<m;j++) {
				mark[i][j]=sc.nextInt();
			}
		}
		int[] tot=new int[n];
		int[] avg=new int[n];
		for(int i=0;i<n;i++) {
			int total=0;
			for(int j=0;j<m;j++) {
				total+=mark[i][j];
			}
			tot[i]=total;
		}
		int max=0;
		for(int i=0;i<tot.length;i++) {
			avg[i]=tot[i]/m;
			if(max<tot[i]) {
				max=tot[i];
			}
		}
		int top=0;
		for(int i=0;i<tot.length;i++) {
			if(max==tot[i]) {
				top+=i;
			}
		}
		System.out.println("total marks of each students:");
		for(int i=0;i<tot.length;i++) {
			System.out.print(tot[i]+" ");
		}
		System.out.println();
		System.out.println("Average mark of each students:");
		for(int i=0;i<avg.length;i++) {
			System.out.print(avg[i]+" ");
		}
		System.out.println("Topper student no:"+top);
	}

}
