import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
public class CollectionDemo2 {
    public static void main(String[] args) {
        ArrayList al= new ArrayList<>();
        al.add("Sushant");
        al.add("Harsh");
        al.add("Anmol");
        al.add("Mahi");
        al.add("Tushar");
        System.out.println("Before remove col size:"+al.size());

        al.remove("Mahi");//remove the element from collection
        System.out.println( "after remove all col size: "+al.size());

        Iterator it= al.iterator();//iterate element one by one
        System.out.println("Iterating collection elemnts one by one");
        while(it.hasNext()){
            String name =(String)it.next();
            System.out.println(name);
            if(name.equals("Tushar")){
                it.remove();
            }
        }
        System.out.println(al);
    }
    
}
