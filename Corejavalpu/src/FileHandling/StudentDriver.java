package FileHandling;
import java.io.*;

public class StudentDriver {
public static void main(String[] args) throws Exception{
	Student s=new Student("avuuu",101);
	
	//to convert java obj to byte
	FileOutputStream fs=new FileOutputStream("demo.txt");
	ObjectOutputStream os=new ObjectOutputStream(fs);
	os.writeObject(s);
	os.close();
	fs.close();
	
	//deserialization
	FileInputStream fis=new FileInputStream("demo.txt");
	ObjectInputStream ois=new ObjectInputStream(fis);
	Student ss=(Student) ois.readObject(); //downcast
	System.out.println(ss.id);
	System.out.println(ss.name);
	
	System.out.println(ss);
	}


}

