import java.io.File;
public class FileHandling {
	public static void main(String[] args) {
		File file = new File("C:\\Users\\susha\\OneDrive\\Desktop\\JAVA\\Practice\\NewFolder");
		file.mkdir();
		System.out.println("NewFolder has been created");
	}
}