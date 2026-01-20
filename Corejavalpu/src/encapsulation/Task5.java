//A library wants to protect the number of 
//available books from being changed directly
package encapsulation;

public class Task5 {
private int books;

public int getBooks() {
	return books;
}

Task5(int books) {
	if(books>=0)
		this.books = books;
	else
		this.books=0;
}

public void issueBook() {
	if (books>0)
		books--;
}

public void returnBook() {
		books++;
}

public static void main(String[] args) {
	Task5 t=new Task5(10);
	  t.issueBook();   
      t.issueBook();   
      t.returnBook();  
	System.out.println(t.getBooks());
}
}
