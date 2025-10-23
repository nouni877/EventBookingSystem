package eventbooking.organizer;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.text.Text;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.List;

public class OrganizerView {

    public void start(Stage stage) {
        OrganizerModel model = new OrganizerModel();
        OrganizerController controller = new OrganizerController(model);

        // 🎟️ Header Title
        Text title = new Text("Event Manager Portal");
        title.getStyleClass().add("title");

        // 🧾 Event Icon
        Image logo = new Image(getClass().getResourceAsStream("/icons/calendar.png"));
        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(70);
        logoView.setFitHeight(70);

        // 📋 Input fields
        TextField idField = new TextField();
        idField.setPromptText("Event ID");
        TextField nameField = new TextField();
        nameField.setPromptText("Event Name");
        TextField dateField = new TextField();
        dateField.setPromptText("Date (e.g. 2025-11-01)");
        TextField locationField = new TextField();
        locationField.setPromptText("Location");

        // 🧾 Event List
        ListView<String> eventList = new ListView<>();
        eventList.setItems(FXCollections.observableArrayList(controller.getEventStrings()));

        // 🔘 Buttons
        Button addBtn = new Button("Add Event");
        Button updateBtn = new Button("Update Event");
        Button deleteBtn = new Button("Delete Event");
        Button refreshBtn = new Button("Refresh List");

        // 🎯 Button actions
        addBtn.setOnAction(e -> controller.handleAddEvent(idField, nameField, dateField, locationField, eventList));

        updateBtn.setOnAction(e -> controller.handleUpdateEvent(
                eventList.getSelectionModel().getSelectedItem(),
                idField, nameField, dateField, locationField, eventList
        ));

        deleteBtn.setOnAction(e -> controller.handleDeleteEvent(
                eventList.getSelectionModel().getSelectedItem(),
                eventList
        ));

        refreshBtn.setOnAction(e ->
                eventList.setItems(FXCollections.observableArrayList(controller.getEventStrings()))
        );

        // 🧱 Layout
        HBox buttonRow = new HBox(15, addBtn, updateBtn, deleteBtn, refreshBtn);
        buttonRow.setAlignment(Pos.CENTER);

        VBox form = new VBox(10, idField, nameField, dateField, locationField, buttonRow);
        form.setAlignment(Pos.CENTER);

        VBox layout = new VBox(25, logoView, title, form, eventList);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 40;");

        // 🎨 Scene
        Scene scene = new Scene(layout, 800, 500);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        // 🖼️ Stage setup
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/icons/ticket.png")));
        stage.setTitle("Event Manager Portal 🎟️");
        stage.setScene(scene);
        stage.show();
    }
}

