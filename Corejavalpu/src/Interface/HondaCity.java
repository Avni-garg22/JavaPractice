package Interface;

 class HondaCity extends Car{
	private int mileage;
	public void setMileage(int mileage) {
		this.mileage=mileage;
	}
 public	int getMileage(){
		return mileage;
	}
 
 public static void main(String[] args) {
	HondaCity h=new HondaCity();
	
	h.setCar(10, false);
	
	System.out.println(h.getisSedan());
	System.out.println(h.getseats());
	h.setMileage(100);
	System.out.println(h.getMileage());
	
}
}
