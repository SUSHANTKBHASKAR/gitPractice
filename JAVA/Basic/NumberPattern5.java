class NumberPattern5{
	public static void main(String[] args) {
		int row=5;
		int str=1;
		int spc=3;
		int num=1;
		for(int i=1;i<=row;i++){
			for(int j=1;j<=spc;j++)
			{
				System.out.print("  ");
			}
			for(int j=1;j<=str;j++)
			{
				System.out.print(num +" ");
			}
			System.out.println();
			if(i<=row/2)
			{
				str+=2;
				num++;
				spc--;
			}
			else{
				str-=2;
				num--;
				spc++;
			}
		}
	}
}