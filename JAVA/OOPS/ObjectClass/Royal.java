class Royal{//Called Class
	// static long getPhoneNumber(){
	// 	System.out.println("Royal Hi bhai hai mere uski number");
	// 	return 7359345845L;
	// }
	// static String getName(){
	// 	System.out.println("Royal Bhai Name Bata uska");
	// 	return "Hello";
	// }
	// static long[] getNumbers(){
	// 	System.out.println("Royal sharing numbers...");
	// 	long[]numbers={8978686876l,687675755757l,76567776786l};
	// 	return numbers;
	// }
	// static Girl getGirlObject(){
	// 	System.out.println("Royal ");
	// }
	static void storeName(String name){
		System.out.println("Recieved name: "+name+" storing it into database");
	}
	static void storeGirlObject(Girl ref){
		System.out.println("Royal Received the Girl Object");
		ref.details();
	}
	static void storePhones(long[]phones){
		System.out.println("Royal Received phone numbers");
		for(long e:phones){
			System.out.println(e);
		}
	}
}