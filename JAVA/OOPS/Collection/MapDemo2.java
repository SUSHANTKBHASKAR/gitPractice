import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
public class MapDemo2 {
    public static void main(String[] args) {

        Map<String,ArrayList<String>>batches = new LinkedHashMap<>();

        ArrayList<String> batch1 = new ArrayList<>();
        batch1.add("Harsh");
        batch1.add("Amit");
        batch1.add("Roji");
        batch1.add("Harsh");

        ArrayList<String> batch2 = new ArrayList<>();
        batch2.add("Harsh");
        batch2.add("Amir");
        batch2.add("Reza");
        batch2.add("Sushant");

        ArrayList<String> batch3 = new ArrayList<>();
        batch3.add("Harish");
        batch3.add("Amar");
        batch3.add("Yana");
        batch3.add("Safi");

        batches.put("Batch1",batch1);
        batches.put("Batch2",batch2);
        batches.put("Batch3",batch3);

        for(Map.Entry<String,ArrayList<String>>entry: batches.entrySet()){
            System.out.println("=="+entry.getKey()+"==");

            for(String student : entry.getValue()){
                System.out.println(student);
            }
            System.out.println();
        }
    }
}