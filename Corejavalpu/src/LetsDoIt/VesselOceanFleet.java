package LetsDoIt;
import java.util.*;

public class VesselOceanFleet {
private String vesselId;
private String vesselName;
private double averageSpeed;
private String vesselType;

VesselOceanFleet(){}
VesselOceanFleet(String vesselId,String vesselName,double averageSpeed,String vesselType){
	this.averageSpeed=averageSpeed;
	this.vesselId=vesselId;
	this.vesselName=vesselName;
	this.vesselType=vesselType;
}

public void setVesselID(String vesselId) {
	this.vesselId=vesselId;
} 
public String getVesselID() {
	return vesselId;
}
public void setVesselName(String vesselName) {
	this.vesselName=vesselName;
}
public String getVesselName() {
	return vesselName;
}
public void setAvgSpeed(double averageSpeed) {
	this.averageSpeed=averageSpeed;
}
public double getAvgSpeed() {
	return averageSpeed;
}
public void setVesselType(String vesselType) {
	this.vesselType=vesselType;
}
public String getVesselType() {
	return vesselType;
}

public static void main(String[] args) {
	VesselUtil util=new VesselUtil();
	
	//hardcoded input
	String[] inputs= {
			"V001:Sea king:25.5:Cargo",
			"V002:Ocean Star:18.0:Tanker",
            "V003:Wave Rider:22.3:Cruise"
	};
	
	String searchId="V001";
	
	//Add vessel details
	  for (String input : inputs) {
          String[] data = input.split(":");

          VesselOceanFleet vessel = new VesselOceanFleet(
                  data[0],
                  data[1],
                  Double.parseDouble(data[2]),
                  data[3]
          );

          util.addVesselPerformance(vessel);
      }
	  // Search vessel by ID
      VesselOceanFleet foundVessel = util.getVesseBylId(searchId);

      if (foundVessel != null) {
          System.out.println(foundVessel.getVesselID() + " | "
                  + foundVessel.getVesselName() + " | "
                  + foundVessel.getVesselType() + " | "
                  + foundVessel.getAvgSpeed() + " knots");
      } else {
          System.out.println("Vessel Id " + searchId + " not found");
      }

      // Display high performance vessels
      System.out.println("High performance vessels are");
      List<VesselOceanFleet> highPerformanceVessels = util.getHighPerformanceVessels();

      for (VesselOceanFleet vessel : highPerformanceVessels) {
          System.out.println(vessel.getVesselID() + " | "
                  + vessel.getVesselName() + " | "
                  + vessel.getVesselType() + " | "
                  + vessel.getAvgSpeed() + " knots");
      }
  
}
}

class VesselUtil{
	private List<VesselOceanFleet> vesselList=new ArrayList<>();
	public List<VesselOceanFleet> getVesselList(){
		return vesselList;
	}
	
	public void setVesselList(List<VesselOceanFleet> vesselList) {
		this.vesselList=vesselList;
		
	}
	
	//req1:
	public void addVesselPerformance(VesselOceanFleet vessel) {
		vesselList.add(vessel);
	}
	
	//req2:
	public VesselOceanFleet getVesseBylId(String vesselId) {
		for(VesselOceanFleet v:vesselList) {
		if(v.getVesselID().equals(vesselId)) {
			return v;
		}
	}
		return null;
		}
	
	//req3:
	public List<VesselOceanFleet> getHighPerformanceVessels(){
		List<VesselOceanFleet> res=new ArrayList<>();
		if(vesselList.isEmpty()) {
			return res;
		}
		
		double maxSpeed=0;
		for(VesselOceanFleet v:vesselList) {
			if(v.getAvgSpeed()>maxSpeed) {
				maxSpeed=v.getAvgSpeed();
			}
		}
		for(VesselOceanFleet v:vesselList){
		if(v.getAvgSpeed()==maxSpeed) {
			res.add(v);
		}
		}
		return res;
	}
}
