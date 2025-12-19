package h2;
import java.util.ArrayList;

public class Bus {
	ArrayList<Passenger> passengers;
	
	public Bus () {
		this.passengers = new ArrayList<>();	
		
	}
	
	public void enterBus(Passenger p) {
		passengers.add(p);
	}
	
	public void exitBus() {
		for (int i = passengers.size()-1; i>=0; i--)
		if (passengers.get(i).planned == passengers.get(i).visited) {
			passengers.remove (i);
		}
	
	}
	
	public void nextStop (Passenger [] boarding) {
		for (int i = 0 ; i < passengers.size(); i++) {
			passengers.get(i).visited ++;
		}
		for (int i = 0; i < boarding.length; i++) {
			passengers.add(boarding[i]);
		}
		exitBus();
	}
	
	public void nextStop () {
		for (int i = 0 ; i < passengers.size(); i++) {
			 passengers.get(i).visited ++;
			
		exitBus();
		}
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets () {
		ArrayList<Passenger> removedP = new ArrayList <>();
		for (int i = passengers.size()-1; i>=0; i--) {
			if (passengers.get(i).ticket != true) {
				removedP.add(0, passengers.get(i));
				passengers.remove(i);				
			}
		}
		return removedP;
	}
	public void transferPassengers(Bus otherBus, String [] passengersNames) {
		for (int i = 0; i < passengers.size(); i++) {
			Passenger p = passengers.get(i);
			for (String q : passengersNames) {
				if (p.name.equals(q)) {
			otherBus.enterBus(p);
			passengers.remove(i);
			i--;
			break;
				}
			}
		}
		
	}

}
