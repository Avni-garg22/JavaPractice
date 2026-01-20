package UpCasting;

public class MainAnimal {
	public static void main(String[] args) {
		Dog d=new Dog();
		Animal a=d;  //upcasted for dog
		
		if(a instanceof Cat) {
		//class cast exception
		Cat c=(Cat)a; //direct downcasting
		c.meow();  
		}else
		{
			Dog d1=(Dog)a;
			d1.bark();
		}
	}

}
