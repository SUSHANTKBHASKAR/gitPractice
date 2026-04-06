class University{
	public static void main(String[] args) {
		Student st1=new Student(101,"Rohit");
		st1.details();
		Student st2=new Student(102,"Mohit");
		//st2.regNum=111 ;//if we try to change the final variable it will through the compilation error
		st2.details();
	}
}