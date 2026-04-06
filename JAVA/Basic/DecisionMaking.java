class DecisionMaking{
	public static void main(String[]args){
		System.out.println("Welcome To ICICI ATM");
		int pin=1234;
		int  apin=1234;
		if(pin==apin){
			System.out.println("You are allowed for transaction");
			int amount=500;
			int balance=1000;
			if(amount<=balance){
				System.out.println(amount+"Withdraw success");
			}
			else
			{
				System.out.println(" Withdraw Amount is more than balance amount ");		
			}
				
}else{
	System.out.println("invalid pin");
}
System.out.println("Thankyou Visit Again");
}
}