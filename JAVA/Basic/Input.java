import java.util.Scanner;
class Input{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		boolean flag=true;
		System.out.println("Enter the number: ");
		int num=sc.nextInt();
		for(int i=2;i<=num/2;i++)
		{
			if(num%i==0)
			{
				flag=false;
				break;
			}
		}
		if(flag){
			System.out.println(num+ " is Prime Number");
		}else{
			System.out.println(num+ " is not Prime Number");
		}
	}
}