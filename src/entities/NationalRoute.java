package entities;

public class NationalRoute extends Route {

    private double durationHours;
    private boolean includesMeal;

    public NationalRoute(String flightCode, String originCity, String destinationCity,
                         String flightDate, String departureTime, String arrivalTime,
                         int totalCapacity, double basePrice,
                         double durationHours, boolean includesMeal) {

        super(flightCode, originCity, destinationCity,
                flightDate, departureTime, arrivalTime, totalCapacity, basePrice);

        this.durationHours = durationHours;
        this.includesMeal = includesMeal;
    }

    @Override
    public double getFinalPrice() {
        return getBasePrice();
    }

    @Override
    public String getRouteType() {
        return "Nacional";
    }

    public double getDurationHours() {
        return durationHours;
    }

    public boolean isIncludesMeal() {
        return includesMeal;
    }

    @Override
    public String toString() {
        return "=== VUELO NACIONAL ===" +
                "\n" + commonInfo() +
                "\n  Duracion      : " + durationHours + " horas" +
                "\n  Alimentacion  : " + (includesMeal ? "Si" : "No");
    }
}