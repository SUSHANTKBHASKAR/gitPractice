class Student1{
	final int regNum;
	String name;
	Student1(int regNum, String name){//Constructor Overloading defining multiple constructor but with Different initialization
		this.regNum=regNum;
		this.name=name;
	}
	Student1(int regNum){
		this.regNum=regNum;
	}
	void details(){
		System.out.println("Registration Number: "+regNum);
		System.out.println("Name: "+name);
	}
}