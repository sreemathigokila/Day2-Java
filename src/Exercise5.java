import java.util.*;
public class Exercise5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[][] departments=new int[3][];
		departments[0]=new int[] {101,102,103};
		departments[1]=new int[] {201,202};
		departments[2]=new int[] {301,302,303,304};
		System.out.println("Department wise employee Count:");
		int tot=0;
		for(int i=0;i<departments.length;i++) {
			System.out.println("Department "+(i+1)+":"+departments[i].length);
			tot+=departments[i].length;
		}
		System.out.println("Total employees:"+tot);
	}

}
