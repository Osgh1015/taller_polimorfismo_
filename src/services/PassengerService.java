package services;

import entities.Passenger;
import repositories.PassengerRepository;

import java.util.ArrayList;

public class PassengerService {

    private PassengerRepository repository = new PassengerRepository();

    public void registerPassenger(Passenger passenger) {

        if (repository.findById(passenger.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un pasajero con esa cedula.");
        }

        if (repository.findByPassport(passenger.getPassport()) != null) {
            throw new IllegalArgumentException("Ya existe un pasajero con ese numero de pasaporte.");
        }

        if (!passenger.getEmail().contains("@")) {
            throw new IllegalArgumentException("El email debe contener el simbolo @.");
        }

        if (passenger.getAge() < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }

        repository.save(passenger);
    }

    public Passenger findById(String id) {
        return repository.findById(id);
    }

    public int getTotalPassengers() {
        return repository.countTotal();
    }

    public ArrayList<Passenger> getAll() {
        return repository.getAll();
    }
}