package eventbooking.attendee;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.text.Text;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class AttendeeView {

    public void start(Stage stage) {
        AttendeeModel model = new AttendeeModel();
        AttendeeController controller = new AttendeeController(model);

        // 🎟️ Header
        Text title = new Text("Book Your Event");
        title.getStyleClass().add("title");

        // 🎫 Icon
        Image logo = new Image(getClass().getResourceAsStream("/icons/ticket2.png"));
        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(70);
        logoView.setFitHeight(70);

        // 🔍 Event list
        ListView<String> eventList = new ListView<>();
        eventList.setItems(FXCollections.observableArrayList(controller.getEventStrings()));

        // 🧾 Name field
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");

        // 🔘 Buttons
        Button bookBtn = new Button("Book Selected Event");
        Button refreshBtn = new Button("Refresh Events");

        // Button actions
        bookBtn.setOnAction(e -> controller.handleBooking(eventList, nameField));
        refreshBtn.setOnAction(e ->
                eventList.setItems(FXCollections.observableArrayList(controller.getEventStrings()))
        );

        // Layouts
        HBox buttonRow = new HBox(15, bookBtn, refreshBtn);
        buttonRow.setAlignment(Pos.CENTER);

        VBox layout = new VBox(25, logoView, title, eventList, nameField, buttonRow);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 40;");

        // 🎨 Scene
        Scene scene = new Scene(layout, 800, 500);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        // 🖼️ Stage setup
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/icons/ticket.png")));
        stage.setTitle("Book Your Event 🎟️");
        stage.setScene(scene);
        stage.show();
    }
}


