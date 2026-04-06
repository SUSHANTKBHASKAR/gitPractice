class Student{
	final int regNum;
	String name;
	Student(int regNum, String name){//User define Constructor
		this.regNum=regNum;
		this.name=name;
	}
	void details(){
		System.out.println("Registration Number: "+regNum);
		System.out.println("Name: "+name);
	}
}