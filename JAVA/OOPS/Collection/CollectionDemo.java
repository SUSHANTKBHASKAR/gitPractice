import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
public class CollectionDemo{
    public static void main(String[] args) {
        ArrayList batch1= new ArrayList<>();
        batch1.add("Harsh");//add elements into collection
        batch1.add("Anmol");
        batch1.add("Sushant");
        batch1.add("Mahi");
        batch1.add("Tushar");
        System.out.println(batch1.size());

        ArrayList batch2= new ArrayList<>();
        batch2.add("Dhruv");//add elements into collection
        batch2.add("Royal");
        batch2.add("Jatin");
        batch2.add("Akash");

        batch1.addAll(batch2);// add another collection into existing collection
        System.out.println(batch1.size());

        // batch2.remove("Akash");//remove the element from collection
        // System.out.println(batch1.size());

        // batch1.removeAll(batch2);
        // System.out.println(batch1.size());

        batch1.retainAll(batch2);//keep batch2 data,but remove batch1 data
        System.out.println(batch1);
        System.out.println(batch1.isEmpty());

        Iterator it= batch1.iterator();

        while (it.hasNext()) {
            String name= (String)it.next();
            if(name.equals("Akash")){
                it.remove();
            }
        }
        System.out.println(batch1);
        
        

    }
}