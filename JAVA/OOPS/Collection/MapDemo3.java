import java.util.*;
import java.util.Map.Entry;
public class MapDemo3{
	public static void main(String[] args) {
		Map<String,String> regBook1 = new HashMap<String,String>();
		regBook1.put("R101", "Harsh");
		regBook1.put("P103", "Amit");
		regBook1.put("K104", "Roji");
		regBook1.put("S104", "Harsh");
		
		Set<String>keys =regBook1.keySet();//get all the keys as a set Collection
		for(String key: keys) {//Iterating keys
			System.out.println(key+"="+regBook1.get(key));//Iterating values by passing key into get()
		}

		System.out.println("===Iterate key value together by using Entry===");
		Set<Entry<String,String>> entrySet = regBook1.entrySet();
		for(Entry<String,String> entry: entrySet){
			System.out.println(entry.getKey()+"="+entry.getValue());
		}
	}
}