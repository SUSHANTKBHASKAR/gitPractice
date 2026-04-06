class Armstrong{
	public static void main(String[] args) {
		int num=153;
		int res=0;
		int dig;
		int temp=num;
		while(temp>0)
		{
			dig=temp%10;
			res=res+(dig*dig*dig);
			temp=temp/10;
		}
		if(res==num)
		{
			System.out.println(num+" is armstrong");
		} else {
			System.out.println(num+" is not armstrong");
		}
	}
}

// class Armstrong{
// 	public static void main(String[] args) {
// 		int num=5;
// 		int cube=1;
// 		for(int i=1;i<=3;i++)
// 		{
// 			cube=cube*num;
// 		}
// 		System.out.println("cube of "+num+" is: "+cube);
// 	}
// }