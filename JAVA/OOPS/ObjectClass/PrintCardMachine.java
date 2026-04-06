class PrintCardMachine{
	static void PrintCard(String name, long phone, String address){
		System.out.println("Printing Card with below details:");
		System.out.println("Name: "+name);
		System.out.println("Phone: "+phone);
		System.out.println("Address: "+address);
	}
	static void PrintCard(String name, long phone, String address,String bg){
		System.out.println("Printing Card with below details:");
		System.out.println("Name: "+name);
		System.out.println("Phone: "+phone);
		System.out.println("Address: "+address);
		System.out.println("Blood Groups: "+bg);
	}
	static void PrintCard(String name, long phone, String address,String bf,int age){
		System.out.println("Printing Card with below details:");
		System.out.println("Name: "+name);
		System.out.println("Phone: "+phone);
		System.out.println("Address: "+address);
		System.out.println();
		System.out.println("Age: "+age);
	}
}