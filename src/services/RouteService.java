package services;

import entities.Route;
import repositories.RouteRepository;

import java.util.ArrayList;

public class RouteService {

    private RouteRepository repository = new RouteRepository();

    public void registerRoute(Route route) {

        if (repository.findByCode(route.getFlightCode()) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un vuelo con ese codigo."
            );
        }

        if (route.getTotalCapacity() <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad total debe ser mayor a 0."
            );
        }

        if (route.getBasePrice() <= 0) {
            throw new IllegalArgumentException(
                    "El precio del vuelo debe ser mayor a cero."
            );
        }

        repository.save(route);
    }

    public Route findByCode(String code) {
        return repository.findByCode(code);
    }

    public ArrayList<Route> getAll() {
        return repository.getAll();
    }
}