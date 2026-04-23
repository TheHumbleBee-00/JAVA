import java.util.*;
public class Main8{
	public static void main(String args[]){
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter n: ");
		int n = sc.nextInt();
		int a[] = new int[n];
		System.out.println("Enter array A elements: ");
		for (int i=0; i<n; i++){
			a[i]=sc.nextInt();
		}
		try{
			try{
				for (int i=0; i<n; i++){
					System.out.println(100/a[i]);
				}
			}
			catch (ArithmeticException e){
				System.out.println("Division by 0");
			}
			try{
				System.out.println("Enter an index: ");
				int b = sc.nextInt();
				System.out.println(a[b]);
			}
			catch(ArrayIndexOutOfBoundsException e){
				System.out.println("Index invalid");
			}
		}
		catch(Exception e){
			System.out.println("Some other exception");
		}
	}
}	