package has_A_Relation;

class Library7Task{
	private String name;
	private Book7Task[] books;
	
	Library7Task(String name){
		this.name=name;
	}
	
	int i=0;
	
	void addBook(String title,String author) {
		if(books==null) {
			books=new Book7Task[3]; 
		}
		
		if(i<books.length) {
			books[i]=new Book7Task(title,author);
			i++;
		}else
			System.out.println("array full");
		
	}
	
	void showBook() {
		if(books==null || i==0) {
			System.out.println("empty");
		}else
			for(int j=0;j<i;j++) {
				books[j].display();
			}
	}
}