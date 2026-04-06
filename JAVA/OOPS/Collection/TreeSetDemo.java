import java.util.*;
class User implements Comparable{
	int id;
	String name;
	User(int id,String name){
		this.id=id;
		this.name=name;
	}
	public int hashCode(){
		return id;
	}
	public boolean equals(Object obj){
		User user=(User)obj;
		return this.hashCode()==user.hashCode();
	}
	public String toString(){
		return name+" "+id;
	}
	public int compareTo(Object obj){
		User existing=(User)obj;//101 rohit and this is current 100 aman
		return this.id-existing.id;
		//100-101=-1 swipe
	}

}
class TreeSetDemo{
	public static void main(String[] args) {
		TreeSet ts=new TreeSet();
		ts.add(new User(101,"Rohit"));
		ts.add(new User(100,"Aman"));
		// ts.add(20);
		// ts.add(10);
		// ts.add(30);
		for(Object obj:ts){
			System.out.println(obj);
		}

	}
}