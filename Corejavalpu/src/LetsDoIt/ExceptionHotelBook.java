package LetsDoIt;
import java.util.*;
import java.time.LocalDate;
import java.time.format.*;


class InvalidBookingDetailsException  extends Exception{
	InvalidBookingDetailsException (String msg){
		super(msg);
	}
}

public class ExceptionHotelBook {
    public static void validateUserDetails(int a,String e,String cc) throws InvalidBookingDetailsException{
    	if(a<18 || a>100) {
    		throw new InvalidBookingDetailsException("Invalid age");
    	}
    	if(e==null||e.isEmpty()||!e.contains("@")||!e.contains(".")||e.lastIndexOf("@")==e.length()-1||e.lastIndexOf(".") < e.indexOf("@") + 2||e.indexOf(".")==e.length()-1) {
    		throw new InvalidBookingDetailsException("Invalid email");
    	}
    	if(cc == null || !cc.matches("\\d{16}")) {
    		throw new InvalidBookingDetailsException("Invalid credit card number");
    	}
    }
	
    public static void validateBookingDetails(String hn, String rt, String cid, String 
    		cod) throws InvalidBookingDetailsException{
    	List<String> l=Arrays.asList("abc","def","ghi");
    	if(!(l.contains(hn))) {
    		throw new InvalidBookingDetailsException("Invalid hotel name");
    	}
    	if(!(rt.equalsIgnoreCase("Standard")||rt.equalsIgnoreCase("Deluxe")||rt.equalsIgnoreCase("suite"))) {
    		throw new InvalidBookingDetailsException("Invalid Room type");
    	}
    	DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd");
    	LocalDate checkInDate;
    	LocalDate checkOutDate;
    	
    	try {
			checkInDate=LocalDate.parse(cid,formatter);
    		checkOutDate=LocalDate.parse(cod,formatter);
    	}catch(DateTimeParseException e) {
    		 throw new InvalidBookingDetailsException("Invalid date format");
    	}
    	
    	if(!checkInDate.isAfter(LocalDate.now())) {
   		 throw new InvalidBookingDetailsException("check should be in future");
   	}
    	
    	if(!checkOutDate.isAfter(checkInDate)) {
    		 throw new InvalidBookingDetailsException("Invalid out date ");
    	}
    	
    }
    
    public static double calculateBookingCost(String rt,int night,boolean bf) {
    	
    	double rate=0;
    	  if (rt.equalsIgnoreCase("Standard"))
              rate = 1000;
          else if (rt.equalsIgnoreCase("Deluxe"))
              rate = 2000;
          else if (rt.equalsIgnoreCase("Suite"))
              rate = 3000;
    	  
    	double total=rate*night;
    	
    	if(bf==true) {
    		total+=100*night;
    	}
    	
    	return total;
    		
    }
	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		try {
			System.out.println("eter age:");
			int age=s.nextInt();
			s.nextLine();
			System.out.println("enter mail: ");
			String email=s.nextLine();
			System.out.println("enter creditCard");
			String cc=s.nextLine();
			
			validateUserDetails(age,email,cc);
			
			System.out.println("enter hotel name");
			String hn=s.nextLine();
			
			System.out.println("enter roomtype: ");
			String rt=s.nextLine();
			rt.compareToIgnoreCase(rt);
			System.out.println("enter checkInDate");
			String cid=s.nextLine();
			System.out.println("enter checkOutDate");
			String cod=s.nextLine();
			
			validateBookingDetails(hn,rt,cid,cod);
			System.out.println("nights?");
			int nights=s.nextInt();
			System.out.println("breakfast included?");
			boolean bf=s.nextBoolean();
			double cost=calculateBookingCost(rt,nights,bf);
			System.out.println(cost);
			
		}catch(InvalidBookingDetailsException e) {
			System.out.println(e.getMessage());
		}
	}
}


