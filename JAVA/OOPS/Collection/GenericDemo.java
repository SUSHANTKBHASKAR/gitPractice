// import java.util.*;
// class  GenericDemo{
// 	public static void main(String[] args) {
// 		ArrayList<String> al = new ArrayList();
// 		al.add("Sushant");
// 		al.add("k");
// 		al.add("Bhaskar");

// 		for(String name: al){
// 			// String name = (String)obj;//no need to perform downcast
// 			System.out.println(name.toUpperCase());
// 		} 
// 	}
// }
import java.util.*;
import java.util.ArrayList;
class GenericDemo {
    public static void main(String[] args) {

        ArrayList<String> a = new ArrayList();

        a.add("Sushant");
        a.add("k");
        a.add("Bhaskar");

        for (String name : a) {
            System.out.println(name.toUpperCase());
        }
    }
}
