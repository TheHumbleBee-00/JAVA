class Member{
	protected int memberId;
	public String name;
	private double walletBalance;
	void setdata(int id, String n, double w){
		memberId = id;
		name = n;
		walletBalance = w;
	}
	void display(){
		System.out.println("Id: " + memberId);
		System.out.println("Name: " + name);
		System.out.println("Balance: " + walletBalance);
	}
}
public class Main4{
	public static void main(String args[]){
	Member obj = new Member ();
	
	obj.setdata(9999,"Ayu", 123456);
	obj.display();
}
}