package doa;

import java.util.ArrayList;
import java.util.List;

import model.Event;

public class EventDaoImpl implements EventDao {

    private List<Event> events = new ArrayList<>();

	@Override
	public void addEvent(Event event) {
		events.add(event);
		
	}

	@Override
	public List<Event> getAllEvents() {
		  return events;
	}

  
}