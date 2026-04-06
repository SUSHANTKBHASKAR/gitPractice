class MyMathApp{
	static int getFact(int num){
		int fact=1;
		for(int i=1;i<=num;i++){
			fact=fact*i;
			// System.out.println("Factorial: "+fact);

		}
		return fact;
	}
}