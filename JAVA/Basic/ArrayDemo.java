class ArrayDemo{
	public static void main(String[] args) {
		Object[] arr = new Object[3];
		String name1 = "Saksham";
		String name2 = "Akash";
		String name3 = "Harsh";
		System.out.println("==========Without array=========");
		System.out.println(name1);
		System.out.println(name2);
		System.out.println(name3);

		//==========Creating Array=========
		String[] students = new String[3];
		students[0] = "Saksham";//initializing the values
		students[1] = "Akash";
		students[2] = "Harsh";

		System.out.println("//===========iterate by using simple for loop=======");
		for(int i=0; i<students.length;i++){
			System.out.println(students[i]);
		}
		System.out.println("===========iterate by using for-each loop=========");
		for(String name: students){
			System.out.println(name);
		}

	}
}