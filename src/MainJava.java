import MovieBooking.*;

import java.time.LocalDateTime;

public class MainJava {
    public static void main(String[] args) {
        System.out.println("This is for LLD Testing");
        //lld for parking slots
        /*List<ParkingSpot> floor1Spots = List.of(
                new ParkingSpot("F1-1", VehicleSize.COMPACT),
                new ParkingSpot("F1-2", VehicleSize.LARGE),
                new ParkingSpot("F1-3", VehicleSize.MOTORCYCLE)
        );

        var floor1 = new ParkingFloor("1", floor1Spots);
        var lot = new ParkingLot(List.of(floor1));

        Vehicle car = new Car("CAR-001");
        Vehicle bike = new Motorcycle("MOTO-01");

        lot.parkVehicle(car);
        lot.parkVehicle(bike);
        lot.showAvailableSpots();

        lot.removeVehicle(car);
        lot.showAvailableSpots();*/
        //lld main for booking system
        // ======== Setup common objects ========
        Theatre theatre = new Theatre();
        theatre.name = "Big Cinema";
        theatre.location = "Bengaluru";

        Screen screen = new Screen();
        screen.name = "Screen 1";
        screen.theatre = theatre;
        theatre.screens.add(screen);

        for (int i = 1; i <= 5; i++) {
            Seat seat = new Seat();
            seat.id = (long) i;
            seat.number = "A" + i;
            screen.seats.add(seat);
        }

        Movie movie = new Movie();
        movie.title = "Inception";
        movie.durationMinutes = 148;

        Show show = new Show();
        show.screen = screen;
        show.movie = movie;
        show.startTime = LocalDateTime.now().plusHours(2);
        screen.shows.add(show);

        User user = new User();
        user.id = 100L;
        user.name = "Alice";

        User user2 = new User();
        user2.id = 100L;
        user2.name = "Uzair";

        System.out.println("\n--- BASIC Booking ---");
        BookingServiceBasic basicService = new BookingServiceBasic(
                new DummyPaymentProcessor(), new ConsoleNotificationService()
        );
        /*boolean mediumSuccess  = basicService.book(user, show, screen.seats.getFirst(), 200.0);
        System.out.println("Medium booking " + (mediumSuccess ? "succeeded." : "failed."));
        mediumSuccess  = basicService.book(user2, show, screen.seats.getFirst(), 200.0);
        System.out.println("Medium booking " + (mediumSuccess ? "succeeded." : "failed."));*/

        Seat firstseat = screen.seats.getFirst();
        Runnable task1 = () -> basicService.book(user, show, screen.seats.getFirst(), 200.0);
        Runnable task2 = () -> basicService.book(user2, show, screen.seats.getFirst(), 200.0);
        new Thread(task1, "User-Thread-1").start();
        new Thread(task2, "User-Thread-2").start();

    }
}
