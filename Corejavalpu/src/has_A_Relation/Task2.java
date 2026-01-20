//2.	A Library has Books. All books should be loaded when the library object is created. 
//Implement this in Java(atleast 23 books)
package has_A_Relation;

public class Task2 {
private int id;
private Task2books[] books;

public void setId(int id) {
	this.id=id;
}

public int getId() {
	return id;
}

public void setBooks(Task2books[] books) {
    this.books = books;
}

// getter
public Task2books[] getBooks() {
    return books;
}
}
