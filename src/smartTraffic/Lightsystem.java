package smartTraffic;

public class Lightsystem {
public static void main(String[]args) {
	String currentsignal = "RED";
boolean isEmergencyVehicleApproaching = false;
 if(isEmergencyVehicleApproaching) {
	 System.out.println("IMMEDIATE GREEN");
 }
	switch(currentsignal) {
	case "RED":
		System.out.println("STOP");
		break;
	case "YELLOW":
		System.out.println("PREPARE TO STOP");
	break;
	case "GREEN":
		System.out.println("GO");
		break;
	default:
		System.out.println("INVALID SIGNAL");
	
	
	
	}
	
		
	
	



	
	
	
	
	
	

}

}