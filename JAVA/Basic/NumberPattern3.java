class NumberPattern3{
	public static void main(String[] args) {
		int row=3;
		int str=1;
		int num=1;
		int spc=3;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=spc;j++)
			{
				System.out.print("  ");
			}
			for(int j=1;j<=str;j++)
			{
				System.out.print(num +" ");
			}
			System.out.println();

			spc--;
			str+=2;
			num++;

			// if(i<=row/2)
			// {
			// 	str+=2;
			// 	spc--;
			// 	num++;
			// }
			// else{
			// 	str-=2;
			// 	spc++;
			// 	num--;
			// }
			
		}
	}
}