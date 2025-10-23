package eventbooking.attendee;

import eventbooking.model.*;
import java.util.ArrayList;
import java.util.List;

public class AttendeeModel {
    private final String EVENTS_FILE = "events.csv";
    private final String BOOKINGS_FILE = "bookings.csv";

    // Load all events
    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        for (String[] data : CSVHandler.readAll(EVENTS_FILE)) {
            if (data.length == 4) {
                events.add(new Event(data[0], data[1], data[2], data[3]));
            }
        }
        return events;
    }

    // Book an event
    public void bookEvent(String eventId, String attendeeName) {
        CSVHandler.writeLine(BOOKINGS_FILE, eventId + "," + attendeeName);
    }
}
