//check the number is palindrome or not
//for eg:121->Palindrome
//for eg:78->not Palindrome
class Palindrome{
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