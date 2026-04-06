// import java.io.*;
// class CheckedExcDemo{
// 	public static void main(String[] args) {
// 		System.out.println("Program starts....");
// 		FileReader fr= newFileReader("path");
// 		System.out.println("file is being Processed for reading");
// 		System.out.println("Program Ends...");
// 	}
// }

import java.io.FileNotFoundException;
import java.io.FileReader;


class CheckedExcDemo {
    public static void main(String[] args) {
        System.out.println("Program Starts...");
        try{
            FileReader fr = new FileReader("C:\\Users\\susha\\OneDrive\\Pictures\\Saved Pictures");
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }
        System.out.println("Program Ends...");
    }
}