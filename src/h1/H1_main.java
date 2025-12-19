package h1;

public class H1_main {

	public static void main(String[] args) {
		PrioListe myList = new PrioListe ();
		Patient A = new Patient("Susanne", 7);
		Patient B = new Patient("Horst", 3);
		Patient C = new Patient("Gisela", 6);
		Patient D = new Patient("Rüdiger", 1);
		myList.addPatient(A);
		myList.addPatient(B);
		myList.addPatient(C);
		myList.addPatient(D);
		
		System.out.println (A.name + " steht an Stelle " + myList.getPosition(A));
		System.out.println (B.name + " steht an Stelle " + myList.getPosition(B));
		System.out.println (C.name + " steht an Stelle " + myList.getPosition(C));
		System.out.println (D.name + " steht an Stelle " + myList.getPosition(D));
		Patient next = myList.getNextPatient();
		System.out.println(next.name + " bitte in Sprechzimmer 2 Platz nehmen.");
		
	}

}
