package model;

import java.time.LocalDate;

public class Event {

    private String eventName;
    private LocalDate startDate;
    private LocalDate endDate;

    public Event(String eventName, LocalDate startDate, LocalDate endDate) {
        this.eventName = eventName;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getEventName() {
        return eventName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    @Override
    public String toString() {
        return "Event [eventName=" + eventName +
                ", startDate=" + startDate +
                ", endDate=" + endDate + "]";
    }
}