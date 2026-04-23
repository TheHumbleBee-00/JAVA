import booking.RentalVehicle;

public class Main5{
	public static void main (String args[]){
		RentalVehicle obj = new RentalVehicle();
		obj.setVehicle("H123HU" , "car" , 12345);
		obj.setRental(5,20);
		obj.calculate();
	}
}