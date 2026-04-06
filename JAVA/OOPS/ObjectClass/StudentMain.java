class StudentMain{
	public static void main(String[] args) {
		StudentClass s1=new StudentClass();
		s1.CollegeName="Chandigarh University";
		s1.id=12314080;
		s1.name="Sushant.k.Bhaskar";
		s1.course="B-Tech CSE";
		s1.cgpa=7.5f;
		s1.student();

		System.out.println("");

		StudentClass st2=new StudentClass();
		st2.id=12314088;
		st2.name="Abhishek Yadav";
		st2.course="B-Tech CSE";
		st2.cgpa=6.5f;
		st2.student();

	}
}