// class NumberPattern7{
// 	public static void main(String[] args) {
// 		int row=5;
// 		int str=5;
// 		int num=1;

// 		for(int i=1;i<=row;i++)
// 		{
// 			int printNum=num;
// 			for(int j=1;j<=str;j++)
// 			{
// 				System.out.print(printNum++ +"  ");
// 				//System.out.print(num+" ");
// 			}

// 			System.out.println();
// 			num++;
// 			str--;
// 		}
// 	}
// }
// class NumberPattern7{
// 	public static void main(String[] args) {
// 		int row=5;
// 		int str=5;
// 		int j;
// 		for(int i=1;i<=row;i++)
// 		{
// 			for(j=i;j<=row;j++)
// 			{
// 				System.out.print(j +"  ");
// 			}
// 			System.out.println();
// 			//j++;
// 			str--;
// 		}
// 	}
// }

class NumberPattern7{
	public static void main(String[] args) {
		int num=121;
		int dig;
		int sum=0;
		int temp=num;
		while(temp>0){
			dig=temp%10;
			sum=sum*10+dig;
			temp=temp/10;
		}
		if(sum==num)
		{
			System.out.println("Palindrome");

		}
		else{
			System.out.println("not Palindrome");
		}
	}
}