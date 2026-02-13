package Collections;

public class Vehicle {
String vehicleNumber;
String type;
String checkpoint;
long timestamp;

public String getVehicleNumber() {
	return vehicleNumber;
}
public String getType() {
	return type;
}
public String getCheckpoint() {
	return checkpoint;
}
public long getTimestamp() {
	return timestamp;
}


public String toString() {
	return "Vehicle Number: "+vehicleNumber+" Type (Car/Bike/Ambulance/FireTruck): "+type+"Checkpoint: "+checkpoint+"Entry added";
}

public boolean equals(Object o) {
	if(this==o)
		return true;
	if(o==null||this.getClass()!=o.getClass())
		return false;
	
	Vehicle v=(Vehicle)o;
	return  vehicleNumber.equals(v.vehicleNumber) && timestamp==v.timestamp;
	
}
//Fields used in equals() MUST be used in hashCode()
@Override
public int hashCode() {
    return vehicleNumber.hashCode() + Long.hashCode(timestamp);
}
}
