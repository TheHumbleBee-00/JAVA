import java.util.*;
public class MuseumTicket{
	String name;
	int age;
	void accept(){
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter name, age");
		name = sc.nextLine();
		age = sc.nextInt();
	}
	void display(){
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		if(age<2)
			System.out.println("Child");
		else if (age>2 && age<70)
			System.out.println("Adult");
		else
			System.out.println("Senior Citizen");
	}
	public static void main(String args[]){
		MuseumTicket obj = new MuseumTicket ();
		obj.accept();
		obj.display();
	}
}