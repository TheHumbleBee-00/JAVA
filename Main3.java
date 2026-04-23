import java.util.*;
class TemperatureOps{
	double CtF(double c){
		return (c * 9/5) +32;
	}
	double FtC (double f){
		return (f-32)* 5/9;
	}
	void CheckIceCream(double temp){
		if (temp <= -18)
			System.out.println("Suitable temp");
		else
			System.out.println("Not suitable");
	}
}
public class Main3{
	public static void main(String args[]){
		Scanner sc = new Scanner ( System.in);
		TemperatureOps obj = new TemperatureOps();
		
		System.out.println("Enter temp in Celcius: ");
		double c = sc.nextDouble();
		System.out.println("Enter temp in Fahrenheit: ");
		double f = sc.nextDouble();
		
		System.out.println("Temp concerted from Celcius to Fahrenheit: " + obj.CtF(c));
		System.out.println("Temp converted from Fahrenheit to Celcuis: " + obj.FtC(f));
		
		System.out.println("Enter temp to check for ice cream (celcius): ");
		double temp = sc.nextDouble();
		obj.CheckIceCream(temp);
	}
}