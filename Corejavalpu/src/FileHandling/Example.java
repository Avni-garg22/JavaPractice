//file class, file reader class, file writer class all are present in java io package

package FileHandling;
import java.io.*;


public class Example {
public static void main(String[] args) throws IOException{
	//create file using file class
	File f=new File("D:FileHandling with files");
	f.mkdir(); //
	
	//creating subfolder
	File f1=new File(f,"Hai");
	f1.mkdirs();
	
	
	File f2=new File("D:filehandling2\\subfolder");
	f2.mkdirs(); //for subfolder
	File f21=new File(f2,"hiii.txt");
	f21.createNewFile();
	//for deleting
	f21.delete();
	
	
	File f3=new File("D:filehandling3");
	f3.mkdirs();
	
	//create file using File class
	File f4=new File("Sample.java"); //it will be created in default folder of system
	f4.createNewFile(); //it means file might be there red line but we throws ioexception
	
	// wee will create file using File Class  in our folder f 
	File f5=new File(f,"Sample.java");
	f5.createNewFile();
	File f6=new File(f,"file2.txt");
	f6.createNewFile();
	File f7=new File(f1,"avi.java");
	f7.createNewFile();
	
	//for getting path of our file
	System.out.println("getting paths: ");
	System.out.println(f.getAbsolutePath());
	System.out.println(f5.getAbsolutePath());
	System.out.println(f6.getAbsolutePath());
	System.out.println(f4.getAbsolutePath()); 
	System.out.println(" ");
	
	
	//method listFile (return file tye of array) will give entire files
	System.out.println("retrieving file names: ");
	File[] folder=f.listFiles();
	if(folder!=null) {
		for(File f9:folder) {
			System.out.println(f9.getName());
		}
	}
	
	System.out.println("filessss in subfolder : ......");
	File[] folder1=f1.listFiles();
	for(File f8:folder1) {
		System.out.println(f8.getName());
	}
	
	//to write the data ----> FileWriter, Goes directly to the file
	FileWriter fw=new FileWriter(f5);
	fw.write("hii girls!!!!!......");
	fw.write("\n");
	fw.write("next line data woww it worked");
	//fw.newLine(); //error
	fw.close(); //for saving data 
	
	
	//BufferWriter: more efficient more faster , Data is first stored in RAM (buffer)
	
	BufferedWriter bw=new BufferedWriter(new FileWriter(f7));
	bw.write("wowwww....");
	bw.newLine(); //not present in FileWriter
	bw.write("class okay....");
	bw.write("\n");
	bw.write("yeah!....");
	bw.close();
	
	//to read the data from the file
	FileReader fr=new FileReader(f7);
	int read;
	while((read=fr.read())!=-1) { //take one by one value nd convert into int value
		System.out.print((char)read); //typecasting
	}
	fr.close();
	
	//to read the data from the file
	FileReader fr1=new FileReader(f7);
	int reads;
	while((reads=fr1.read())!=-1) { //take one by one value nd convert into int value
		System.out.print(reads); //No typecasting
	}
	fr.close();
	System.out.println("");
	
	//To read data from the file using bufferedReader
	BufferedReader br=new BufferedReader(new FileReader(f7));
	String reading;
	while((reading=br.readLine())!=null) {
		System.out.println(reading);
	}
	br.close();
	
	//for deleting particular file
	File f20=new File("D:FileHandling with files\\Sample.java");
	f20.delete();
}
}
