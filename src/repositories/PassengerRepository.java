package repositories;

import entities.Passenger;
import java.util.ArrayList;

public class PassengerRepository {

    private ArrayList<Passenger> passengerList = new ArrayList<>();

    public void save(Passenger passenger) {
        passengerList.add(passenger);
    }

    public Passenger findById(String id) {

        for (Passenger p : passengerList) {

            if (p.getId().equals(id)) {
                return p;
            }
        }

        return null;
    }

    public Passenger findByPassport(String passport) {

        for (Passenger p : passengerList) {

            if (p.getPassport().equals(passport)) {
                return p;
            }
        }

        return null;
    }

    public ArrayList<Passenger> getAll() {
        return passengerList;
    }

    public int countTotal() {
        return passengerList.size();
    }
}