class ArrayProblem1{
	public static void main(String[] args) {
		int [] arr = {4,1,2,5,3};
		int max= arr[0];
		for(int i=0;i<arr.length;i++){
			System.out.println(arr[i]);
		}
		for(int i=1;i<arr.length;i++){
			if(arr[i]>max){
				max=arr[i];
		   }
		}
		System.out.println("Max: "+ max);

		
	}
}