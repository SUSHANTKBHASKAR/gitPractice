import java.util.Scanner;
interface Connection{
	public abstract void connect();
}

class Driver{
	static Connection getConnection(String type){
		if(type.equals("Mysql")){
			return new Mysql();
		}else if(type.equals("Oracle")){
			return new Oracle();
		}else if(type.equals("Mongodb")){
			return new Mongodb();
		}else{
			return null;

		}
	}
}
class Mysql implements Connection{
	public void connect(){
		System.out.println("Successfully Connected Mysql Database...");
	}
}

class Oracle implements Connection{
	public void connect(){
		System.out.println("Successfully Connected Oracle Database...");
	}
}

class Mongodb implements Connection{
	public void connect(){
		System.out.println("Successfully Connected Mongodb Database...");
	}
}

class Database{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String type;
		System.out.println("Enter the type of Database you want to connect");
		type=sc.nextLine();
		Connection c= Driver.getConnection(type);
		c.connect();
	}
}