import java.util.*;
class LinkedHashSetDemo{
	public static void main(String[] args) {
		LinkedHashSet lhs=new LinkedHashSet();
		lhs.add("Rohit");
		lhs.add("Aman");
		lhs.add("Kiran");
		lhs.add("Jhony");
		for(Object obj:lhs){
			String name=(String) obj;
			System.out.println(obj);
		}

	}
}