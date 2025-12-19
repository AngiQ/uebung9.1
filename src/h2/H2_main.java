package h2;

public class H2_main {

	public static void main(String[] args) {
		Bus A = new Bus();
		Bus B = new Bus();
		Passenger G = new Passenger("Gandalf", 2, true);
		Passenger F = new Passenger("Frodo", 3, true);
		Passenger GG = new Passenger("Gollum", 6, false);
		Passenger [] boarding = {new Passenger("Legolas", 1, true)};
		String [] passengerNames = {"Frodo"};
		
		A.enterBus(G);
		A.enterBus(F);
		A.enterBus(GG);
		System.out.print("Nächster Halt: Auenland. Folgende Passagiere steigen ein: ");
		for (Passenger p : A.passengers) {
			System.out.print(p.name + ", ");
		}
		System.out.println();
		A.nextStop();
		A.nextStop(boarding);
		System.out.print("Nächster Halt: Mordor. Folgende Passagiere sind im Bus: ");
		for (Passenger p : A.passengers) {
			System.out.print(p.name + ", ");
		}
		System.out.println();
		A.findPassengersWithoutTickets();
		System.out.print("Manche Reisende haben kein Ticket und müssen uns verlassen. Wer noch bleiben darf: ");
		for (Passenger p : A.passengers) {
			System.out.print(p.name + ", ");
		}
		System.out.println();
		A.transferPassengers(B, passengerNames);
		System.out.print("Folgende Reisende nehmen einen anderen Weg: ");
		for (Passenger p : B.passengers) {
			System.out.print(p.name + ", ");
		}
		System.out.println();
		
		
		

	}

}
