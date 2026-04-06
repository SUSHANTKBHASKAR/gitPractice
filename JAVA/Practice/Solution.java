import java.util.Scanner;
class Solution{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n,target,i,j,sum=0;
		System.out.println("Enter the no of elemnts:");
		n=sc.nextInt();
		int []arr=new int[n];

		System.out.println("Enter the target value");
		target=sc.nextInt();
		for(i=0;i<n;i++)
		{
			System.out.println("Enter the array elemnts:");
			arr[i]=sc.nextInt();
		}
		boolean found=false;
		for( i=0;i<n;i++){
			for(j=i+1;j<n;j++){
				sum=arr[i]+arr[j];
				if(sum==target){
					System.out.println("["+i+","+j+"]");
					found=true;
					return;
				}
			}
		}
		if(!found){
			System.out.println("No Pair");
		}
	}
}