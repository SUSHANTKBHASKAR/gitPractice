class driving{
	public static void fillForm(String name,int age,String address){

		System.out.println("Form Details are:");
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Address: "+address);
	}


	public  static void validation(String name, int age) throws AgeNotValidException{
		System.out.println("*********Verification is under Process********");
		if( age >=18){
			System.out.println(name+ " Age is valid for license");
		}
		else{
			throw new AgeNotValidException();
		}
	}

	public static void generateLicense(String name,int age,String address){
		System.out.println("Your License is Under Process");
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Address: "+address);
		System.out.println("License Generated");
	}
}


class ThrowDemo{
	public static void main(String[] args) {
		String name="Sushant";
		int age=17;
		String address="Bareilly";
		driving d = new driving();
		d.fillForm(name,age,address);
		try{
			d.validation(name, age) ;
			d.generateLicense(name,age,address);
		} catch(AgeNotValidException e){
			System.out.println(e.getMessage());	
		}
		System.out.println("Program ends..");
		
	}
}