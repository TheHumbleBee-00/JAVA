class Main14{
	public static void main (String args[]){
		int count =0;
		if(args.length != 8){
			System.out.println("Please enter only 8 integers");
			return;
		}
		System.out.println("Numbers greater than 50:");
		for (int i=0; i<8; i++){
			int num = Integer.parseInt(args[i]);
			if(num>50){
				System.out.println(num);
				count++;
			}
		}
		System.out.println("Number of numbers greater than 50 =" + count);
	}
}