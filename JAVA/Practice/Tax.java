// import java.util.Scanner;
// class Tax{
// 	public static void main(String[] args) {
// 		Scanner sc = new Scanner(System.in);
// 		int basic_salary;
// 		float da,hra,gross_salary;
// 		System.out.println("Please Enter Your Basic Salary:");
// 		basic_salary=sc.nextInt();
// 		if(basic_salary<=20000) {
// 			System.out.println("DA IS 10% of Basic salary");
// 			da=(10*basic_salary)/100;
// 			System.out.println("DA: "+da);
// 			System.out.println("HRA IS 15% OF Basic salary");
// 			hra=(15*basic_salary)/100;
// 			System.out.println("HRA: "+hra);
// 			gross_salary=basic_salary+da+hra;
// 			System.out.println("GROSS-SALARY: "+gross_salary);
// 		} else if(basic_salary>=200001 && basic_salary<=40000) {
// 			System.out.println("DA IS 12% of Basic salary");
// 			da=(12*basic_salary)/100;
// 			System.out.println("DA: "+da);
// 			System.out.println("HRA IS 20% of Basic Salary");
// 			hra=(20*basic_salary)/100;
// 			System.out.println("HRA: "+hra);
// 			gross_salary=basic_salary+da+hra;
// 			System.out.println("GROSS-SALARY: "+gross_salary);
// 		} else {
// 			System.out.println("DA IS 15% of Basic salary");
// 			da=(15*basic_salary)/100;
// 			System.out.println("DA: "+da);
// 			System.out.println("HRA IS 25% of Basic salary");
// 			hra=(25*basic_salary)/100;
// 			System.out.println("HRA: "+hra);
// 			gross_salary=basic_salary+da+hra;
// 			System.out.println("GROSS-SALARY: "+gross_salary);
// 		}
// 	}
// }

import java.util.*;

class Tax {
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
