package has_A_Relation;

public class Task2Main {
	public static void main(String[] args) {
		Task2 t=new Task2();
		Task2books[] arr= {
				new Task2books().setName("The Secret"),
				new Task2books().setName("Atomic Habits"),
	            new Task2books().setName("Rich Dad Poor Dad")
		};
		
		t.setBooks(arr);
		for(int i=0;i<arr.length;i++) {
			System.out.println(t.getBooks()[i].getName());
		}
		
	}

}
