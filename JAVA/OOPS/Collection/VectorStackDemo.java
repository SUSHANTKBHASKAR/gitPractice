import  java.util.*;
public class VectorStackDemo {

    public static void main(String[] args) {
        Stack<String> v  = new Stack();
        v.add("Ram");
        v.add("Karan");
        v.add("Prabhat");

        while(v.size()>0){
            System.out.println(v.pop().toUpperCase());
        }
    }
    
}