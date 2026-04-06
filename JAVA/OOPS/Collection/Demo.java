import java.util.*;
class Demo{
    public static void main(String[] args) {
        ArrayList al= new ArrayList();
        LinkedList ll=new LinkedList();
        int size=100000;
        for(int i=1;i<=size;i++){
            al.add(i);
            ll.add(i);
        }
        long start = System.nanoTime();
        al.get(size/2);
        long end=System.nanoTime();
        System.out.println("ArrayList, Total time taken to get mid element: "+(end - start));

        start = System.nanoTime();
        ll.get(size/2);
        end=System.nanoTime();
        System.out.println("Linked List, Total time taken to get mid element: "+(end - start));
    }
}
