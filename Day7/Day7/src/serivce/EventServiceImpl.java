package serivce;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import doa.EventDao;
import doa.EventDaoImpl;
import model.Event;

public class EventServiceImpl implements EventService {

    private EventDao dao;

    public EventServiceImpl() {
        dao = new EventDaoImpl();
    }

    @Override
    public void addEvent(Event event) {

        if (event.getEndDate().isBefore(event.getStartDate())) {
            throw new IllegalArgumentException(
                    "End date cannot be before start date");
        }

        dao.addEvent(event);
    }

    @Override
    public long getDuration(Event event) {
        return ChronoUnit.DAYS.between(
                event.getStartDate(),
                event.getEndDate()) + 1;
    }

    @Override
    public String getStatus(Event event) {

        LocalDate today = LocalDate.now();

        if (today.isBefore(event.getStartDate()))
            return "Upcoming";

        if (today.isAfter(event.getEndDate()))
            return "Completed";

        return "Ongoing";
    }

    @Override
    public boolean isOverlap(Event e1, Event e2) {

        return !(e1.getEndDate().isBefore(e2.getStartDate())
                || e1.getStartDate().isAfter(e2.getEndDate()));
    }

    @Override
    public Event getEarliestEvent() {

        return dao.getAllEvents()
                .stream()
                .min(Comparator.comparing(Event::getStartDate))
                .orElse(null);
    }

    @Override
    public Event getLatestEvent() {

        return dao.getAllEvents()
                .stream()
                .max(Comparator.comparing(Event::getEndDate))
                .orElse(null);
    }

    @Override
    public long daysRemaining(Event event) {

        if (LocalDate.now().isBefore(event.getStartDate()))
            return ChronoUnit.DAYS.between(
                    LocalDate.now(),
                    event.getStartDate());

        return 0;
    }

    @Override
    public List<Event> getEventsBetween(LocalDate from,
                                        LocalDate to) {

        return dao.getAllEvents()
                .stream()
                .filter(e -> !e.getStartDate().isAfter(to)
                        && !e.getEndDate().isBefore(from))
                .collect(Collectors.toList());
    }

    @Override
    public List<Event> getAllEvents() {
        return dao.getAllEvents();
    }
}
