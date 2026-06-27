import java.util.*;
public class Exercise3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		ArrayList<Integer> l1=new ArrayList<>();
		ArrayList<Integer> l2=new ArrayList<>();
		for(int i=0;i<n;i++) {
			if(arr[i]==0) {
				l1.add(arr[i]);
			}
			else {
				l2.add(arr[i]);
			}
		}
		l2.addAll(l1);
		System.out.println(l2);
	}

}
