import java.util.TreeMap;
import java.util.Map;
public class TreeMapDemo {
	public static void main(String[] args) {
		Map<String, String> regBook = new TreeMap<String, String>();
		regBook.put("R101", "Harsh");
		regBook.put("P103", "Amit");
		regBook.put("K104", "Roji");
		regBook.put("S104", "Harsh");
		System.out.println(regBook);

	}
}