package h2;

import java.util.ArrayList;

public class Bus {
	public ArrayList<Passenger> passengers;

	public Bus() {
		passengers = new ArrayList<>();
	}

	public void enterBus(Passenger p) {
		passengers.add(p);
	}

	private void exitBus() {
		for (Passenger p : passengers) {
			if (p.visited == p.planned) {
				passengers.remove(p);
			}
		}
	}

	public void nextStop(Passenger[] boarding) {
		for (Passenger p : passengers) {
			p.visited++;
		}

		exitBus();

		for (Passenger p : boarding) {
			passengers.add(p);
		}
	}

	public void nextStop() {
		for (Passenger p : passengers) {
			p.visited++;
		}

		exitBus();
	}

	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList <Passenger> withoutTickets = new ArrayList <> ();
		for (Passenger p : passengers) {
			if (!p.ticket) {
				passengers.remove(p);
				withoutTickets.add(p);
			}
		}
		
		return withoutTickets;

	}

	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		for(Passenger p : passengers) {
			for (String name: passengerNames) {
				if(p.name == name) {
					otherBus.enterBus(p);
					passengers.remove(p);
				}
			}
		}

	}
}
