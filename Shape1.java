import drawingtools.CircleTools;
import drawingtools.RectangleTools;
import java.util.*;

public class Shape1{
	public static void main (String args[]){
		Scanner sc = new Scanner (System.in);
		CircleTools a = new CircleTools();
		RectangleTools b = new RectangleTools();
		
		System.out.println("Enter the Radius of circle and the length and breadth of the rectangle");
		int r = sc.nextInt();
		int l = sc.nextInt();
		int br = sc.nextInt();
		
		System.out.println("The area of circle = " + a.area(r) + " and perimeter = " + a.perimeter(r));
		System.out.println("The area of rectangle = " + b.area(l,br) + " and perimeter = " + b.perimeter(l,br));
	}
}