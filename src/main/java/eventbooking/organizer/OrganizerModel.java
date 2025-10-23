package eventbooking.organizer;

import eventbooking.model.Event;
import eventbooking.model.CSVHandler;

import java.util.List;
import java.util.ArrayList;

public class OrganizerModel {
    private final String FILE_PATH = "events.csv";

    // Save a new event to the CSV file
    public void addEvent(Event event) {
        CSVHandler.writeLine(FILE_PATH, event.toCSV());
    }

    // Read all events from CSV
    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        for (String[] data : CSVHandler.readAll(FILE_PATH)) {
            if (data.length == 4) {
                events.add(new Event(data[0], data[1], data[2], data[3]));
            }
        }
        return events;
    }

    // 🗑️ Delete event by matching line
    public void deleteEventByName(String selectedItem) {
        List<Event> events = getAllEvents();
        events.removeIf(e -> selectedItem.contains(e.getName()));

        saveAllEvents(events);
    }

    // ✏️ Update event
    public void updateEvent(String selectedItem, String id, String name, String date, String location) {
        List<Event> events = getAllEvents();
        for (int i = 0; i < events.size(); i++) {
            if (selectedItem.contains(events.get(i).getName())) {
                events.set(i, new Event(id, name, date, location));
                break;
            }
        }
        saveAllEvents(events);
    }

    // 💾 Helper to rewrite CSV
    private void saveAllEvents(List<Event> events) {
        try (java.io.FileWriter writer = new java.io.FileWriter("events.csv")) {
            for (Event e : events) {
                writer.write(e.toCSV() + "\n");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}
