class MovieBooking{
	void validSeats(int seats){
		if(seats <0 || seats > 80)
			throw new IllegalArgumentException ("Invalid number of seats");
		else
			System.out.println("Seats booked");
	}
	void validPay(double amt){
		if(amt<=0)
			throw new ArithmeticException ("Invalid amount");
		else
			System.out.println("Payment Successful");
	}
	public static void main (String args[]){
		MovieBooking obj = new MovieBooking();
		
		try{
			obj.validSeats(10);
			obj.validPay(0);
		}
		catch(IllegalArgumentException e){
			System.out.println("Seats Error: " + e.getMessage());
		}
		catch (ArithmeticException e){
			System.out.println("Payment Error: " + e.getMessage());
		}
		finally{
			System.out.println("Booking ended");
		}
	}
}
