package encapsulation;

public class MethodChaining{
	private int price;
	private String color;
public MethodChaining setPrice(int price){
		this.price=price;
		
		return this;
		
	}
	public MethodChaining setColor(String color) {
		this.color=color;
		System.out.println(color);
		return this;
	}
	
	public int getPrice() {
		return price;
	}
	
	public String getColor() {
		return color;
	}
	
	
	public static void main(String[] args) {
		MethodChaining m=new MethodChaining();
		System.out.println(m.setPrice(100).setColor("Black").getPrice());// or like this
	String s=new MethodChaining().setPrice(124).setColor("Black").getColor(); //storing inside a variable having datatype of value it will print
	System.out.println(s);
	
	System.out.println(new MethodChaining().setPrice(120).setColor("Black").getPrice());
	}
	
	
}