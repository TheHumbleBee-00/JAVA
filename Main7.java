import java.util.*;
public class Main7{
	public static void main(String args[]){
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter n: ");
		int n = sc.nextInt();
		int a[] = new int[n];
		int b[] = new int[n];
		int c[] = new int[n];
		
		for(int i =0; i<n; i++){
			System.out.println("For student" + (i+1) + " enter quiz: ");
			a[i]=sc.nextInt();
		}
		for(int i =0; i<n; i++){
			System.out.println("For student" + (i+1) + " enter assignment: ");
			b[i]=sc.nextInt();
		}
		for(int i =0; i<n; i++){
			c[i]=a[i]+b[i];
		}
		for(int i=0; i<n; i++){
			System.out.println("Total for student " +(i+1) + ": "+ c[i]);
		}
	}
}