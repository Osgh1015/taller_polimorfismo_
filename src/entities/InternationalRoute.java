package entities;

public class InternationalRoute extends Route {

    private String destinationCountry;
    private boolean visaRequired;
    private double internationalFee;

    public InternationalRoute(String flightCode, String originCity, String destinationCity,
                              String flightDate, String departureTime, String arrivalTime,
                              int totalCapacity, double basePrice,
                              String destinationCountry, boolean visaRequired, double internationalFee) {

        super(flightCode, originCity, destinationCity,
                flightDate, departureTime, arrivalTime, totalCapacity, basePrice);

        this.destinationCountry = destinationCountry;
        this.visaRequired = visaRequired;
        this.internationalFee = internationalFee;
    }

    @Override
    public double getFinalPrice() {
        return getBasePrice() + internationalFee;
    }

    @Override
    public String getRouteType() {
        return "Internacional";
    }

    public String getDestinationCountry() {
        return destinationCountry;
    }

    public boolean isVisaRequired() {
        return visaRequired;
    }

    public double getInternationalFee() {
        return internationalFee;
    }

    @Override
    public String toString() {
        return "=== VUELO INTERNACIONAL ===" +
                "\n" + commonInfo() +
                "\n  Pais destino  : " + destinationCountry +
                "\n  Requiere visa : " + (visaRequired ? "Si" : "No") +
                "\n  Cargo intern. : $" + String.format("%,.0f", internationalFee);
    }
}