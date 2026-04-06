import java.util.Scanner;

public class ExceptionDemo {
    public static void main(String[] args) {
        System.out.println("Start....");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 1 no : ");
        int i = sc.nextInt();
        System.out.println("Enter the 2 nu.");
        int j = sc.nextInt();
        
        try {
            int res = i/j;
            System.out.println("result : "+res);
        } catch (ArithmeticException e) {
            e.printStackTrace();
        }

        
        System.out.println("End...");
    }
}