import entities.*;
import services.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static PassengerService passengerService = new PassengerService();
    private static RouteService     routeService     = new RouteService();
    private static ReservationService reservationService = new ReservationService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadExampleData();
        showMainMenu();
    }

    private static void showMainMenu() {
        int option;
        do {
            System.out.println("\n+======================================+");
            System.out.println("|     >>> BIENVENIDO A FLUXIOAIR <<<   |");
            System.out.println("+======================================+");
            System.out.println("|  1. Gestion de Pasajeros             |");
            System.out.println("|  2. Gestion de Vuelos                |");
            System.out.println("|  3. Reservas                         |");
            System.out.println("|  4. Estadisticas y Reportes          |");
            System.out.println("|  0. Salir                            |");
            System.out.println("+======================================+");
            System.out.print("  Seleccione una opcion: ");
            option = readInteger();

            switch (option) {
                case 1 -> passengerMenu();
                case 2 -> flightMenu();
                case 3 -> reservationMenu();
                case 4 -> reportsMenu();
                case 0 -> System.out.println("\nHasta pronto! Gracias por volar con FluxioAir.");
                default -> System.out.println("  [!] Opcion no valida.");
            }
        } while (option != 0);
    }

    private static void passengerMenu() {
        int option;
        do {
            System.out.println("\n--- GESTION DE PASAJEROS ---");
            System.out.println("  1. Registrar nuevo pasajero");
            System.out.println("  2. Buscar pasajero por cedula");
            System.out.println("  3. Listar todos los pasajeros");
            System.out.println("  0. Volver al menu principal");
            System.out.print("  Seleccione: ");
            option = readInteger();

            switch (option) {
                case 1 -> registerPassenger();
                case 2 -> searchPassenger();
                case 3 -> listPassengers();
                case 0 -> {}
                default -> System.out.println("  [!] Opcion no valida.");
            }
        } while (option != 0);
    }

    private static void registerPassenger() {
        System.out.println("\n--- REGISTRAR PASAJERO ---");
        try {
            System.out.print("  Cedula        : "); String id          = scanner.nextLine().trim();
            System.out.print("  Nombres       : "); String firstName   = scanner.nextLine().trim();
            System.out.print("  Apellidos     : "); String lastName    = scanner.nextLine().trim();
            System.out.print("  Edad          : "); int age            = readInteger();
            System.out.print("  Email         : "); String email       = scanner.nextLine().trim();
            System.out.print("  Telefono      : "); String phone       = scanner.nextLine().trim();
            System.out.print("  Pasaporte     : "); String passport    = scanner.nextLine().trim();
            System.out.print("  Nacionalidad  : "); String nationality = scanner.nextLine().trim();

            Passenger passenger = new Passenger(
                    id, firstName, lastName, age,
                    email, phone, passport, nationality
            );

            passengerService.registerPassenger(passenger);

            System.out.println("  [OK] Pasajero registrado exitosamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("  [ERROR] " + e.getMessage());
        }
    }

    private static void searchPassenger() {
        System.out.print("\n  Ingrese la cedula: ");
        String id = scanner.nextLine().trim();

        Passenger passenger = passengerService.findById(id);

        if (passenger == null) {
            System.out.println("  [!] No se encontro el pasajero con esa cedula.");
        } else {
            System.out.println("\n" + passenger);
        }
    }

    private static void listPassengers() {
        ArrayList<Passenger> allPassengers = passengerService.getAll();

        if (allPassengers.isEmpty()) {
            System.out.println("  [i] No hay pasajeros registrados.");
            return;
        }

        System.out.println("\n--- LISTA DE PASAJEROS (" + allPassengers.size() + ") ---");

        for (Passenger passenger : allPassengers) {
            System.out.println("  * " + passenger.getId() + " | " +
                    passenger.getFirstName() + " " + passenger.getLastName() +
                    " | " + passenger.getNationality());
        }
    }

    private static void flightMenu() {
        int option;
        do {
            System.out.println("\n--- GESTION DE VUELOS ---");
            System.out.println("  1. Registrar vuelo nacional");
            System.out.println("  2. Registrar vuelo internacional");
            System.out.println("  3. Buscar vuelo por codigo");
            System.out.println("  4. Listar todos los vuelos");
            System.out.println("  0. Volver al menu principal");
            System.out.print("  Seleccione: ");
            option = readInteger();

            switch (option) {
                case 1 -> registerNationalFlight();
                case 2 -> registerInternationalFlight();
                case 3 -> searchFlight();
                case 4 -> listFlights();
                case 0 -> {}
                default -> System.out.println("  [!] Opcion no valida.");
            }
        } while (option != 0);
    }

    private static void registerNationalFlight() {
        System.out.println("\n--- REGISTRAR VUELO NACIONAL ---");

        try {
            String[] commonData = readCommonData();

            System.out.print("  Duracion (horas)    : ");
            double duration = readDecimal();

            System.out.print("  Incluye comida (s/n): ");
            boolean includesMeal = scanner.nextLine().trim().equalsIgnoreCase("s");

            NationalRoute route = new NationalRoute(
                    commonData[0], commonData[1], commonData[2],
                    commonData[3], commonData[4], commonData[5],
                    Integer.parseInt(commonData[6]), Double.parseDouble(commonData[7]),
                    duration, includesMeal
            );

            routeService.registerRoute(route);

            System.out.println("  [OK] Vuelo nacional registrado. Precio final: $" +
                    String.format("%,.0f", route.getFinalPrice()));

        } catch (IllegalArgumentException e) {
            System.out.println("  [ERROR] " + e.getMessage());
        }
    }

    private static void registerInternationalFlight() {
        System.out.println("\n--- REGISTRAR VUELO INTERNACIONAL ---");

        try {
            String[] commonData = readCommonData();

            System.out.print("  Pais de destino      : ");
            String country = scanner.nextLine().trim();

            System.out.print("  Requiere visa (s/n)  : ");
            boolean visaRequired = scanner.nextLine().trim().equalsIgnoreCase("s");

            System.out.print("  Cargo internacional  : ");
            double internationalFee = readDecimal();

            InternationalRoute route = new InternationalRoute(
                    commonData[0], commonData[1], commonData[2],
                    commonData[3], commonData[4], commonData[5],
                    Integer.parseInt(commonData[6]), Double.parseDouble(commonData[7]),
                    country, visaRequired, internationalFee
            );

            routeService.registerRoute(route);

            System.out.println("  [OK] Vuelo internacional registrado. Precio final: $" +
                    String.format("%,.0f", route.getFinalPrice()));

        } catch (IllegalArgumentException e) {
            System.out.println("  [ERROR] " + e.getMessage());
        }
    }

    private static String[] readCommonData() {
        System.out.print("  Codigo de vuelo     : "); String code        = scanner.nextLine().trim();
        System.out.print("  Ciudad origen       : "); String origin      = scanner.nextLine().trim();
        System.out.print("  Ciudad destino      : "); String destination = scanner.nextLine().trim();
        System.out.print("  Fecha (DD/MM/YYYY)  : "); String date        = scanner.nextLine().trim();
        System.out.print("  Hora salida (HH:MM) : "); String departure   = scanner.nextLine().trim();
        System.out.print("  Hora llegada (HH:MM): "); String arrival     = scanner.nextLine().trim();
        System.out.print("  Capacidad total     : "); String capacity    = String.valueOf(readInteger());
        System.out.print("  Precio base         : "); String price       = String.valueOf(readDecimal());

        return new String[]{
                code, origin, destination,
                date, departure, arrival,
                capacity, price
        };
    }

    private static void searchFlight() {
        System.out.print("\n  Ingrese el codigo del vuelo: ");

        String code = scanner.nextLine().trim();

        Route route = routeService.findByCode(code);

        if (route == null) {
            System.out.println("  [!] No se encontro el vuelo con ese codigo.");
        } else {
            System.out.println("\n" + route);
        }
    }

    private static void listFlights() {
        ArrayList<Route> allRoutes = routeService.getAll();

        if (allRoutes.isEmpty()) {
            System.out.println("  [i] No hay vuelos registrados.");
            return;
        }

        System.out.println("\n--- LISTA DE VUELOS (" + allRoutes.size() + ") ---");

        for (Route route : allRoutes) {

            System.out.printf(
                    "  * %-8s | %-15s | %-12s -> %-12s | Disp: %3d | Precio: $%,.0f | %s%n",

                    route.getFlightCode(),
                    route.getRouteType(),
                    route.getOriginCity(),
                    route.getDestinationCity(),
                    route.getAvailableSeats(),
                    route.getFinalPrice(),
                    route.getStatus()
            );
        }
    }

    private static void reservationMenu() {
        int option;
        do {
            System.out.println("\n--- RESERVAS ---");
            System.out.println("  1. Crear nueva reserva");
            System.out.println("  2. Cancelar reserva");
            System.out.println("  3. Buscar reserva por codigo");
            System.out.println("  0. Volver al menu principal");
            System.out.print("  Seleccione: ");

            option = readInteger();

            switch (option) {
                case 1 -> createReservation();
                case 2 -> cancelReservation();
                case 3 -> searchReservation();
                case 0 -> {}
                default -> System.out.println("  [!] Opcion no valida.");
            }
        } while (option != 0);
    }

    private static void createReservation() {
        System.out.println("\n--- CREAR RESERVA ---");

        try {
            System.out.print("  Cedula del pasajero  : ");
            String id = scanner.nextLine().trim();

            System.out.print("  Codigo del vuelo     : ");
            String code = scanner.nextLine().trim();

            System.out.print("  Cantidad de asientos : ");
            int seats = readInteger();

            Passenger passenger = passengerService.findById(id);

            if (passenger == null)
                throw new IllegalArgumentException("No se encontro el pasajero con esa cedula.");

            Route route = routeService.findByCode(code);

            if (route == null)
                throw new IllegalArgumentException("No se encontro el vuelo con ese codigo.");

            java.time.LocalDate today = java.time.LocalDate.now();

            String date = today.getDayOfMonth() + "/" +
                    today.getMonthValue() + "/" +
                    today.getYear();

            Reservation reservation =
                    reservationService.createReservation(
                            passenger, route, seats, date
                    );

            System.out.println("\n  [OK] Reserva creada exitosamente.");
            System.out.println(reservation);

        } catch (IllegalArgumentException e) {
            System.out.println("  [ERROR] " + e.getMessage());
        }
    }

    private static void cancelReservation() {
        System.out.print("\n  Codigo de reserva a cancelar: ");

        String code = scanner.nextLine().trim();

        try {
            reservationService.cancelReservation(code);

            System.out.println("  [OK] Reserva cancelada. Los asientos han sido liberados.");

        } catch (IllegalArgumentException e) {
            System.out.println("  [ERROR] " + e.getMessage());
        }
    }

    private static void searchReservation() {
        System.out.print("\n  Ingrese el codigo de la reserva: ");

        String code = scanner.nextLine().trim();

        Reservation reservation = reservationService.findByCode(code);

        if (reservation == null) {
            System.out.println("  [!] No se encontro la reserva con ese codigo.");
        } else {
            System.out.println("\n" + reservation);
        }
    }

    private static void reportsMenu() {
        int option;

        do {
            System.out.println("\n--- ESTADISTICAS Y REPORTES ---");
            System.out.println("  1. Total de pasajeros registrados");
            System.out.println("  2. Reservas de un pasajero");
            System.out.println("  3. Consultar reserva por codigo");
            System.out.println("  0. Volver al menu principal");
            System.out.print("  Seleccione: ");

            option = readInteger();

            switch (option) {

                case 1 ->
                        System.out.println(
                                "  [i] Total de pasajeros registrados: " +
                                        passengerService.getTotalPassengers()
                        );

                case 2 -> reservationsByPassenger();

                case 3 -> searchReservation();

                case 0 -> {}

                default -> System.out.println("  [!] Opcion no valida.");
            }

        } while (option != 0);
    }

    private static void reservationsByPassenger() {
        System.out.print("\n  Ingrese la cedula del pasajero: ");

        String id = scanner.nextLine().trim();

        Passenger passenger = passengerService.findById(id);

        if (passenger == null) {
            System.out.println("  [!] No se encontro el pasajero con esa cedula.");
            return;
        }

        ArrayList<Reservation> reservationList =
                reservationService.findByPassenger(id);

        System.out.println("\n  Reservas de " +
                passenger.getFirstName() + " " +
                passenger.getLastName() + ":");

        if (reservationList.isEmpty()) {

            System.out.println("  [i] Este pasajero no tiene reservas.");

        } else {

            for (Reservation reservation : reservationList) {
                System.out.println("\n" + reservation);
            }
        }
    }

    private static void loadExampleData() {

        try {

            passengerService.registerPassenger(
                    new Passenger(
                            "1234567890", "Juan", "Perez", 35,
                            "juan.perez@email.com", "3001234567",
                            "P12345678", "Colombiana"
                    )
            );

            passengerService.registerPassenger(
                    new Passenger(
                            "9876543210", "Maria", "Garcia", 28,
                            "maria.garcia@email.com", "3109876543",
                            "P87654321", "Colombiana"
                    )
            );

        } catch (Exception ignored) {}

        try {

            routeService.registerRoute(
                    new NationalRoute(
                            "GA001", "Bogota", "Cartagena",
                            "20/06/2025", "07:00", "08:30",
                            150, 280000, 1.5, true
                    )
            );

            routeService.registerRoute(
                    new InternationalRoute(
                            "GA100", "Bogota", "Miami",
                            "15/12/2025", "08:00", "13:00",
                            180, 800000,
                            "Estados Unidos", true, 100000
                    )
            );

        } catch (Exception ignored) {}

        System.out.println("  [i] Datos de ejemplo cargados: 2 pasajeros, 2 vuelos.");
    }

    private static int readInteger() {

        while (true) {

            try {

                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.print("  [!] Ingrese un numero entero valido: ");
            }
        }
    }

    private static double readDecimal() {

        while (true) {

            try {

                return Double.parseDouble(scanner.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.print("  [!] Ingrese un numero valido: ");
            }
        }
    }
}