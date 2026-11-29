package doa;

import java.util.List;

import model.Event;

public interface EventDao {

    void addEvent(Event event);

    List<Event> getAllEvents();
}