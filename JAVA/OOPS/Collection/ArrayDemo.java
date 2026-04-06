class ArrayList{
	int []arr=new int[3];
	int index=0;
	void add(int num){
		if(arr.length==index){
			System.out.println("Array is full can't add "+num);
			int[] newArr= new int[arr.length*2];
			for(int i=0;i<arr.length;i++){
				newArr[i]=arr[i];
			}
			System.out.println(num+"added at "+index);
			newArr[index++]=num;
		}else {
			System.out.println(num+ "Added at "+index);
			arr[index++]=num;
		}
	}
}
class ArrayDemo{
	public static void main(String[] args) {
		ArrayList al= new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
	}
}