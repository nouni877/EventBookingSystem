package eventbooking.model;

public class Booking {
    private String eventId;
    private String attendeeName;

    public Booking(String eventId, String attendeeName) {
        this.eventId = eventId;
        this.attendeeName = attendeeName;
    }

    public String getEventId() {
        return eventId;
    }

    public String getAttendeeName() {
        return attendeeName;
    }

    public String toCSV() {
        return eventId + "," + attendeeName;
    }
}
