public class finallyBlockDemo{
	public static void main(String[] args) {
		System.out.println("Program starts...");
		int i = 10;
		int j = 2;
		try{
			int res = i/j;
			System.out.println("Result: "+ res);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("Finally block ke andar vaala code hamesha chalega weather exception arises or not.....");
		}
		System.out.println("Program end...");
	}
}