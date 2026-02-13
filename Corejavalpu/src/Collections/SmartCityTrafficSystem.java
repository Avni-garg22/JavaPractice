package Collections;
import java.util.*;

public class SmartCityTrafficSystem {
ArrayList<Vehicle> logs=new ArrayList<>();
LinkedList<Vehicle> lastEntries=new LinkedList<>();
HashMap<String,List<Vehicle>> checkpointMap=new HashMap<>();
HashMap<String,Vehicle> vehicleLookup=new HashMap<>();
PriorityQueue<Vehicle> emergencyQueue =new PriorityQueue<>();

public static void main(String[] args) {}
	public void addEntry(Vehicle v) {
		logs.add(v);
	}
	
	public void removeDuplicates() {
		HashSet<Vehicle> set=new HashSet<>(logs);
		logs.clear();
		logs.addAll(set);
		
	}

}
