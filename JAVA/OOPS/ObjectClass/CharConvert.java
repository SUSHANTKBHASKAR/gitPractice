class CharConvert{
	public static void main(String[] args) {
		String str="Sushant k Bhaskar";
		int index=str.indexOf('a');
		System.out.println("first occurence of a: "+index); 
		int secondIndex=str.indexOf('a',index+1);
		System.out.println("Second Occurence a: "+secondIndex);
		
		
	}
}