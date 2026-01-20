package Strings;

public class StringBuff {
public static void main(String[] args) {
	StringBuffer s=new StringBuffer("hi");
	System.out.println(s.capacity());
	
	StringBuffer s1=new StringBuffer(5); //newCapacity = (oldCapacity * 2) + 2
	System.out.println(s1.capacity());
	
	s1.append("heeeeeee");  //Adds text at the end of the buffer
	
	System.out.println("StringBuffer  Methods");
	System.out.println(s1.capacity()); //now formula (initial*2)+2;
	
	System.out.println(s1.length());
	System.out.println(s1.insert(1, "wiiiiiiow"));  //Inserts string at given index ...Shifts existing characters to the right
	System.out.println(s1.insert(2, 0)); //Converts 0 → "0"
	System.out.println(s1.reverse());  //Changes original object (mutable)
	System.out.println(s1.charAt(3));  //Returns character at given index
	System.out.println(s1.indexOf("ww"));  //Returns -1 if not found
	System.out.println(s1.lastIndexOf("w",5)); //Searches backward
	System.out.println(s1.delete(1, 3));
	System.out.println(s1.deleteCharAt(7)); //Removes single character
	System.out.println(s1.replace(1, 3, "Av"));  //two index value nd replace with string..in string class it relace particular char with other
//	System.out.println(s1.setCharAt(0, 's'));  //cant be printed: void
	s1.setCharAt(0, 's');
	System.out.println(s1); //No new object created (mutable)

	
}
}
