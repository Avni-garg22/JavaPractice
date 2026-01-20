//A mobile phone volume should be between 0 and 100.
//Users should not set it directly.
package encapsulation;

public class Task4 {
	private int volume;
	
	 public Task4(int volume) {
	        if (volume >= 0 && volume <= 100)
	            this.volume = volume;
	        else
	            this.volume = 0;   // default safe value
	    }
	
	public void setVolume(int volume) {
		if(volume>0 && volume<100)
			this.volume=volume;
		else
			System.out.println("Volume must be between 0 and 100");
	}
	
	public int getVolume() {
		return volume;
	}

	public static void main(String[] args) {
		Task4 t=new Task4(20);
		t.setVolume(110);
		t.setVolume(10);
		System.out.println(t.getVolume());
	}
}
