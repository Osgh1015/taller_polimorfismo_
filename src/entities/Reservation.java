package entities;

public class Reservation {

    private String reservationCode;
    private Passenger passenger;
    private Route route;
    private int reservedSeats;
    private String reservationDate;
    private double totalPrice;
    private String status;

    public Reservation(String reservationCode, Passenger passenger, Route route,
                       int reservedSeats, String reservationDate) {

        this.reservationCode = reservationCode;
        this.passenger = passenger;
        this.route = route;
        this.reservedSeats = reservedSeats;
        this.reservationDate = reservationDate;
        this.totalPrice = route.getFinalPrice() * reservedSeats;
        this.status = "Confirmada";
    }

    public String getReservationCode() { return reservationCode; }
    public Passenger getPassenger()    { return passenger; }
    public Route getRoute()            { return route; }
    public int getReservedSeats()      { return reservedSeats; }
    public String getReservationDate() { return reservationDate; }
    public double getTotalPrice()      { return totalPrice; }
    public String getStatus()          { return status; }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "=== RESERVA ===" +
                "\n  Codigo reserva : " + reservationCode +
                "\n  Pasajero       : " + passenger.getFirstName() + " " + passenger.getLastName() +
                "\n  Cedula         : " + passenger.getId() +
                "\n  Vuelo          : " + route.getFlightCode() +
                "\n  Ruta           : " + route.getOriginCity() + " -> " + route.getDestinationCity() +
                "\n  Tipo vuelo     : " + route.getRouteType() +
                "\n  Fecha vuelo    : " + route.getFlightDate() +
                "\n  Asientos       : " + reservedSeats +
                "\n  Precio total   : $" + String.format("%,.0f", totalPrice) +
                "\n  Fecha reserva  : " + reservationDate +
                "\n  Estado         : " + status;
    }
}