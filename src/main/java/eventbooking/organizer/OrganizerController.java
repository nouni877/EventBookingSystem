package eventbooking.organizer;

import eventbooking.model.Event;
import javafx.scene.control.*;
import javafx.collections.FXCollections;  // ✅ add this line
import java.util.List;
import java.util.stream.Collectors;


public class OrganizerController {
    private OrganizerModel model;

    public OrganizerController(OrganizerModel model) {
        this.model = model;
    }

    // Handles adding a new event
    public void handleAddEvent(TextField id, TextField name, TextField date, TextField location, ListView<String> listView) {
        if (id.getText().isEmpty() || name.getText().isEmpty() || date.getText().isEmpty() || location.getText().isEmpty()) {
            showAlert("Please fill all fields!");
            return;
        }

        Event event = new Event(id.getText(), name.getText(), date.getText(), location.getText());
        model.addEvent(event);

        listView.getItems().add(event.toString());
        showAlert("Event added successfully!");

        id.clear();
        name.clear();
        date.clear();
        location.clear();
    }

    // Load all existing events
    public List<String> getEventStrings() {
        return model.getAllEvents().stream()
                .map(Event::toString)
                .collect(Collectors.toList());
    }

    // Helper for alerts
    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // 🗑️ Delete an event
    public void handleDeleteEvent(String selectedItem, ListView<String> listView) {
        if (selectedItem == null) {
            showAlert("Please select an event to delete.");
            return;
        }

        // Confirm deletion
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete this event?");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                model.deleteEventByName(selectedItem);
                listView.setItems(FXCollections.observableArrayList(getEventStrings()));
                showAlert("Event deleted successfully!");
            }
        });
    }

    // ✏️ Update an event
    public void handleUpdateEvent(String selectedItem, TextField id, TextField name,
                                  TextField date, TextField location, ListView<String> listView) {
        if (selectedItem == null) {
            showAlert("Please select an event to update.");
            return;
        }

        if (id.getText().isEmpty() || name.getText().isEmpty() || date.getText().isEmpty() || location.getText().isEmpty()) {
            showAlert("Please fill all fields before updating.");
            return;
        }

        model.updateEvent(selectedItem, id.getText(), name.getText(), date.getText(), location.getText());
        listView.setItems(FXCollections.observableArrayList(getEventStrings()));
        showAlert("Event updated successfully!");

        id.clear(); name.clear(); date.clear(); location.clear();
    }

}
