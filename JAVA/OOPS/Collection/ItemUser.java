class ItemUser implements Comparable{
	int ProductId;
	String ProductName;
	int ProductPrice;

	ItemUser(int ProductId, String ProductName, int ProductPrice){
		this.ProductId=ProductId;
		this.ProductName=ProductName;
		this.ProductPrice=ProductPrice;
	}

	public int hashCode(){
		return ProductId;
	}

	public boolean equals(Object obj){
		ItemUser iu= (ItemUser)obj;
		return this.hashCode()==iu.hashCode();
	}

	public String toString(){
		return ProductId+" "+ProductName+" "+ ProductPrice;
	} 

	public int compareTo(Object obj){
		ItemUser exist = (ItemUser)obj;
		return this.ProductId - exist.ProductId ;
	}
}
class IdWiseDesc implements Comparator{
	public int compare(Object obj1, Object obj2){
		ItemUser current =(ItemUser)obj1;
		ItemUser existing =(ItemUser)obj2;
		return existing.ProductId-current.ProductId;
	}
}