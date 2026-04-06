class Linga {
    String name = "Sushant";
    int reg = 12314080;

    void Name(){
        System.out.println(name.hashCode());
    } 

}



class StrClass {
    public static void main(String[] args) {
        Linga l = new Linga();
        
        // Hash code of object
        System.out.println("Object HashCode: " + l.hashCode());
        
        // Hash code of String
        System.out.println("Name HashCode: " + l.name.hashCode());

        l.Name();

    }
}
