package repositories;

import entities.Route;
import java.util.ArrayList;

public class RouteRepository {

    private ArrayList<Route> routeList = new ArrayList<>();

    public void save(Route route) {
        routeList.add(route);
    }

    public Route findByCode(String code) {

        for (Route r : routeList) {

            if (r.getFlightCode().equals(code)) {
                return r;
            }
        }

        return null;
    }

    public ArrayList<Route> getAll() {
        return routeList;
    }
}