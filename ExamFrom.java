class ExamFrom{
	
	void checkAge(int age) throws IllegalArgumentException{
		if (age < 18) 
			throw new IllegalArgumentException ("Age must be over 18");
		else
			System.out.println("Age is valid");
	}
	void checkMarks(double marks) throws ArithmeticException{
		if(marks <0 || marks > 100) 
			throw new ArithmeticException ("Marks must be between 0 and 100");
		else
			System.out.println("Valid marks");
	}
	public static void main(String args[]){
		ExamFrom obj = new ExamFrom();
		try {
			obj.checkAge(19);
			obj.checkMarks(121);
		}
		catch(IllegalArgumentException e){
			System.out.println("Age error: " + e.getMessage());
		}
		catch(ArithmeticException e){
			System.out.println("Marks error: " +e.getMessage());
		}
	}
}