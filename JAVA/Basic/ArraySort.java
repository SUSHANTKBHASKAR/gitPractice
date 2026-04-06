import java.util.Scanner;
class ArraySort{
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
		int temp;
		for(int i=0;i<n/2;i++){
			for(int j=i+1;j<n;j++){
				if(arr[i]>arr[j]){
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
				if(arr[i]<arr[j]){
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println("sort");
		for(int i=0;i<n;i++){
			System.out.println(arr[i]);
		}

	}
}