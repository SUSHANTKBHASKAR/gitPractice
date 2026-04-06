import java.util.*;
class ItemTreeSet{
	public static void main(String[] args) {
		TreeSet treeSet = new TreeSet(new IdWiseDesc());
		treeSet.add(new ItemUser(101,"Apple",50));
		treeSet.add(new ItemUser(102,"Mango Juice",100));
		treeSet.add(new ItemUser(103,"Chips",20));
		treeSet.add(new ItemUser(104,"Eraser",10));
		treeSet.add(new ItemUser(103,"Chips",20));
		treeSet.add(new ItemUser(104,"Eraser",10));

		System.out.println("Printing Items Details using TreeSet ");
		for(Object obj: treeSet){
			ItemUser iu = (ItemUser)obj;
			System.out.println(obj);
		}
	}
}