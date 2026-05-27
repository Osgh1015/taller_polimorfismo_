package services;

import entities.Passenger;
import entities.Reservation;
import entities.Route;
import repositories.ReservationRepository;

import java.util.ArrayList;

public class ReservationService {

    private ReservationRepository repository = new ReservationRepository();

    public Reservation createReservation(Passenger passenger, Route route,
                                         int seats, String date) {

        if (!route.getStatus().equals("Programado")) {
            throw new IllegalArgumentException(
                    "No se puede reservar en un vuelo que no esta en estado 'Programado'."
            );
        }

        if (seats < 1 || seats > 5) {
            throw new IllegalArgumentException(
                    "No se pueden reservar mas de 5 asientos por reserva. (Minimo 1, maximo 5)."
            );
        }

        if (route.getAvailableSeats() < seats) {
            throw new IllegalArgumentException(
                    "No hay asientos disponibles para este vuelo."
            );
        }

        String code = repository.generateCode();

        Reservation reservation =
                new Reservation(code, passenger, route, seats, date);

        route.reserveSeats(seats);

        repository.save(reservation);

        return reservation;
    }

    public void cancelReservation(String code) {

        Reservation reservation = repository.findByCode(code);

        if (reservation == null) {
            throw new IllegalArgumentException(
                    "No se encontro la reserva con ese codigo."
            );
        }

        if (reservation.getStatus().equals("Cancelada")) {
            throw new IllegalArgumentException(
                    "La reserva ya se encuentra cancelada."
            );
        }

        reservation.setStatus("Cancelada");

        reservation.getRoute().releaseSeats(
                reservation.getReservedSeats()
        );
    }

    public Reservation findByCode(String code) {
        return repository.findByCode(code);
    }

    public ArrayList<Reservation> findByPassenger(String id) {
        return repository.findByPassengerId(id);
    }

    public ArrayList<Reservation> getAll() {
        return repository.getAll();
    }
}