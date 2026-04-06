import java.util.*;
class ItemLinkedHashSet{
	public static void main(String[] args) {
		LinkedHashSet lh = new LinkedHashSet();
		lh.add(new ItemUser(101,"Football",4000));
		lh.add(new ItemUser(102,"Bat",3000));
		lh.add(new ItemUser(103,"Gaming Console",40000));
		lh.add(new ItemUser(104,"Fridge",50000));
		lh.add(new ItemUser(103,"Gaming Console",40000));
		lh.add(new ItemUser(104,"Fridge",50000));

		System.out.println("Printing Items Details using LinkedHashSet ");
		System.out.println();
		for(Object obj: lh){
			ItemUser iu = (ItemUser)obj;
			System.out.println( iu.ProductId + " " + iu.ProductName + " " + iu.ProductPrice );
		}
	}
}