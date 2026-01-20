package Interface;

 class Wegan extends Car{
private int mileage;
public void setMileage(int mileage) {
	this.mileage=mileage;
}
 public	int getMileage(){
		return mileage;
	}
 
 public static void main(String[] args) {
	Wegan w=new Wegan();
	w.setCar(20,true);
	System.out.println(w.getisSedan());
	w.setMileage(287);
	System.out.println(w.getMileage());
	System.out.println(w.getseats());
}

}
