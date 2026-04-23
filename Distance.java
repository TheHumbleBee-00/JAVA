import java.util.*;
public class Distance{
	public static void main(String args[]){
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter number of trips: ");
		int n = sc.nextInt();
		int d[] = new int[n];
		int t[] = new int[n];
		int s[] = new int[n];
		System.out.println("Enter distance: ");
		for (int i=0; i<n; i++){
			d[i]=sc.nextInt();
		}
		System.out.println("Enter time: ");
		for (int i=0; i<n; i++){
			t[i]=sc.nextInt();
		}
		try{
			for (int i=0; i<n; i++){
			s[i]=d[i]/t[i];
		}
		}
		catch(ArithmeticException e){
			System.out.println("Time is 0");
		}
		finally{
		int c =0;
		for(int i=0; i<n; i++){
			c = c + s[i];
		}
		int avg = c/n;
		System.out.println("The average speed = "+avg);
		}
	}
}