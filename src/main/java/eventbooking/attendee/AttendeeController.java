package eventbooking.attendee;

import eventbooking.model.Event;
import javafx.scene.control.*;
import java.util.List;
import java.util.stream.Collectors;

public class AttendeeController {
    private AttendeeModel model;

    // ✅ Constructor that accepts a model
    public AttendeeController(AttendeeModel model) {
        this.model = model;
    }

    // Load all events from CSV
    public List<String> getEventStrings() {
        return model.getAllEvents()
                .stream()
                .map(Event::toString)
                .collect(Collectors.toList());
    }

    // Handle booking when button clicked
    public void handleBooking(ListView<String> eventList, TextField nameField) {
        String selected = eventList.getSelectionModel().getSelectedItem();
        String name = nameField.getText();

        if (selected == null || name.isEmpty()) {
            showAlert("Please select an event and enter your name.");
            return;
        }

        // Get event ID (assumes first word in event string is ID)
        String eventId = selected.split(" ")[0];
        model.bookEvent(eventId, name);

        showAlert("Booking confirmed for " + name + "!");
        nameField.clear();
    }

    // Helper alert method
    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
