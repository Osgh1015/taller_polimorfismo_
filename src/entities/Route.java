package entities;

public abstract class Route {

    private String flightCode;
    private String originCity;
    private String destinationCity;
    private String flightDate;
    private String departureTime;
    private String arrivalTime;
    private int totalCapacity;
    private int availableSeats;
    private double basePrice;
    private String status;

    public Route(String flightCode, String originCity, String destinationCity,
                 String flightDate, String departureTime, String arrivalTime,
                 int totalCapacity, double basePrice) {

        this.flightCode = flightCode;
        this.originCity = originCity;
        this.destinationCity = destinationCity;
        this.flightDate = flightDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.totalCapacity = totalCapacity;
        this.availableSeats = totalCapacity;
        this.basePrice = basePrice;
        this.status = "Programado";
    }

    public abstract double getFinalPrice();

    public abstract String getRouteType();

    protected String commonInfo() {

        return "  Codigo        : " + flightCode +
                "\n  Tipo          : " + getRouteType() +
                "\n  Origen        : " + originCity +
                "\n  Destino       : " + destinationCity +
                "\n  Fecha         : " + flightDate +
                "\n  Salida        : " + departureTime +
                "\n  Llegada       : " + arrivalTime +
                "\n  Capacidad     : " + totalCapacity +
                "\n  Disponibles   : " + availableSeats +
                "\n  Precio base   : $" + String.format("%,.0f", basePrice) +
                "\n  Precio final  : $" + String.format("%,.0f", getFinalPrice()) +
                "\n  Estado        : " + status;
    }

    // Getters
    public String getFlightCode()      { return flightCode; }
    public String getOriginCity()      { return originCity; }
    public String getDestinationCity() { return destinationCity; }
    public String getFlightDate()      { return flightDate; }
    public String getDepartureTime()   { return departureTime; }
    public String getArrivalTime()     { return arrivalTime; }
    public int getTotalCapacity()      { return totalCapacity; }
    public int getAvailableSeats()     { return availableSeats; }
    public double getBasePrice()       { return basePrice; }
    public String getStatus()          { return status; }

    // Setters
    public void setStatus(String status) {
        this.status = status;
    }

    public void setAvailableSeats(int seats) {
        this.availableSeats = seats;
    }

    public void reserveSeats(int quantity) {
        availableSeats -= quantity;
    }

    public void releaseSeats(int quantity) {
        availableSeats += quantity;
    }
}