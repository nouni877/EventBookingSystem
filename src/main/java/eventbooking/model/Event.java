package eventbooking.model;

public class Event {
    private String id;
    private String name;
    private String date;
    private String location;

    public Event(String id, String name, String date, String location) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.location = location;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

    // Convert to CSV line
    public String toCSV() {
        return id + "," + name + "," + date + "," + location;
    }

    @Override
    public String toString() {
        return name + " (" + date + ") - " + location;
    }
}
