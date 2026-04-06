class ArrayProblem3{
	public static void main(String[] args) {
		int [] arr = {4,6,1,2,5,3};
		int max= arr[0];
		int secondMax= Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++){
			System.out.println(arr[i]);
		}
		for(int i=1;i<arr.length;i++){
			if(arr[i]>max){
				secondMax=max;
				max=arr[i];
		    }
		    else if(arr[i]>secondMax && arr[i]!=max){
		    	secondMax=arr[i];
		    }
		}
		System.out.println("Max: "+ max);
		System.out.println("Second Max: "+ secondMax);

		
	}
}