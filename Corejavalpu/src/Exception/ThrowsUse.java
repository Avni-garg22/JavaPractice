package Exception;
import java.io.*;


public class ThrowsUse {
	 static void readFile(String filename) throws IOException{
		FileReader r=new FileReader(filename);
	}

	public static void main(String[] args) {
		try {
			readFile("test.txt");
		}catch(IOException e) {
			System.out.println("file not found: "+e.getMessage());
		}
	}
}
