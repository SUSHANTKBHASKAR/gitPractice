class LoopDemo{
	public static void main(String[] args) {
		for(int i=1;i<=3;i++)//iteration is fixed, best uses array iteration
		{
			System.out.println("for iteration "+i);
		}
		//Iteration is not fixed, best uses collection
		int j=1;
		while(j<=3)
		{
			System.out.println("While iteration "+j);
			j++;
		}



		int k=1;
		do{
			System.out.println("do-while iteration "+k);
			k++;
		}while(k<=3);
	}
}