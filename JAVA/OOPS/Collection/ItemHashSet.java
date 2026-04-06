import java.util.*;
class ItemHashSet{
	public static void main(String[] args) {
		HashSet hs = new HashSet();
		hs.add(new ItemUser(101,"Laptop",30000));
		hs.add(new ItemUser(102,"Mobile",29000));
		hs.add(new ItemUser(103,"Charger",200));
		hs.add(new ItemUser(103,"Charger",200));
		hs.add(new ItemUser(102,"Mobile",29000));

		System.out.println("Printing Items Details Using Hash Set");
		for(Object obj: hs){
			ItemUser itemUser=(ItemUser)obj;
			System.out.println(itemUser.ProductId + " " + " " + itemUser.ProductName + " " + itemUser.ProductPrice);
		}
	}
}