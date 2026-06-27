import java.util.*;
public class Exercise2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array:");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter the elements:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		Arrays.sort(arr);
		ArrayList<Integer> l=new ArrayList<>();
		for(int i=0;i<n;i++) {
			if(!l.contains(arr[i])) {
				l.add(arr[i]);
			}
		}
		System.out.println("The Second largest is:"+l.get(l.size()-2));
	}

}
