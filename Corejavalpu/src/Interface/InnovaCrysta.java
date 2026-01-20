package Interface;

class InnovaCrysta extends Car{
	private int mileage;
	
	public void setMileage(int mileage) {
		this.mileage=mileage;
	}
	
	public int getMileage() {
		return mileage;
	}
	
	public static void main(String[] args) {
		InnovaCrysta i=new InnovaCrysta();
		i.setCar(7, false);
		i.setMileage(234);
		System.out.println();
	}
	
	
}
