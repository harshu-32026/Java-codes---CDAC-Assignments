package test;

import java.time.LocalDate;

import model.Event;
import serivce.EventServiceImpl;
import serivce.EventService;

public class EventManagementApp {

    public static void main(String[] args) {

        EventService service = new EventServiceImpl();

        service.addEvent(
                new Event("Java Workshop",
                        LocalDate.of(2026, 9, 20),
                        LocalDate.of(2026, 9, 22)));

        service.addEvent(
                new Event("Hackathon",
                        LocalDate.of(2026, 9, 25),
                        LocalDate.of(2026, 9, 27)));

        service.addEvent(
                new Event("Tech Fest",
                        LocalDate.of(2026, 10, 1),
                        LocalDate.of(2026, 10, 3)));

        System.out.println("All Events");

        for (Event e : service.getAllEvents()) {

            System.out.println(e);
            System.out.println("Duration : "
                    + service.getDuration(e));

            System.out.println("Status : "
                    + service.getStatus(e));

            System.out.println();
        }

        System.out.println("Earliest Event : "
                + service.getEarliestEvent());

        System.out.println("Latest Event : "
                + service.getLatestEvent());

        System.out.println();

        System.out.println("Events Between Dates");

        service.getEventsBetween(
                LocalDate.of(2026, 9, 21),
                LocalDate.of(2026, 9, 30))
                .forEach(System.out::println);
    }
}
