package repositories;

import entities.Reservation;
import java.util.ArrayList;

public class ReservationRepository {

    private ArrayList<Reservation> reservationList = new ArrayList<>();
    private int codeCounter = 1;

    public void save(Reservation reservation) {
        reservationList.add(reservation);
    }

    public Reservation findByCode(String code) {

        for (Reservation r : reservationList) {

            if (r.getReservationCode().equals(code)) {
                return r;
            }
        }

        return null;
    }

    public ArrayList<Reservation> findByPassengerId(String id) {

        ArrayList<Reservation> result = new ArrayList<>();

        for (Reservation r : reservationList) {

            if (r.getPassenger().getId().equals(id)) {
                result.add(r);
            }
        }

        return result;
    }

    public ArrayList<Reservation> getAll() {
        return reservationList;
    }

    public String generateCode() {
        return "R" + String.format("%03d", codeCounter++);
    }
}