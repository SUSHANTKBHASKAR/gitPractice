import java.util.Scanner;
class ArrayProblem4{
	public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Size of the array: ");
		n=sc.nextInt();
		int []arr=new int[n];
		for(int i=0;i<n;i++){
			System.out.println("Enter the  Elements: ");
			arr[i]=sc.nextInt();
		}
		System.out.println("Array Elements are: ");
		for(int i=0;i<n;i++){
			System.out.println(arr[i]);
		}

	}
}