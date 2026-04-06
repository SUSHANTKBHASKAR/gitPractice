import java.util.Scanner;
class User{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num;
		System.out.println("Enter the number: ");
		num=sc.nextInt();
		int res=MyMathApp.getFact(num);
		System.out.println("Factorial is: "+res);
	}
}