package serivce;

import java.time.LocalDate;
import java.util.List;

import model.Event;

public interface EventService {

    void addEvent(Event event);

    long getDuration(Event event);

    String getStatus(Event event);

    boolean isOverlap(Event e1, Event e2);

    Event getEarliestEvent();

    Event getLatestEvent();

    long daysRemaining(Event event);

    List<Event> getEventsBetween(LocalDate from, LocalDate to);

    List<Event> getAllEvents();
}