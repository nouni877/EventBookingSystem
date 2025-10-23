package eventbooking;

import eventbooking.organizer.OrganizerView;
import eventbooking.attendee.AttendeeView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // 🎟️ Title
        Text title = new Text("Event Booking System");
        title.getStyleClass().add("title");

        // 🎨 Icon (matches Welcome screen)
        Image logo = new Image(getClass().getResourceAsStream("/icons/ticket.png"));
        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(80);
        logoView.setFitHeight(80);

        // 🧭 Buttons
        Button organizerBtn = new Button("Organizer Interface");
        Button attendeeBtn = new Button("Attendee Interface");

        // Open each view
        organizerBtn.setOnAction(e -> new OrganizerView().start(new Stage()));
        attendeeBtn.setOnAction(e -> new AttendeeView().start(new Stage()));

        // 🧱 Layout
        VBox root = new VBox(25, logoView, title, organizerBtn, attendeeBtn);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 50;");

        // 🎨 Scene with global CSS theme
        Scene scene = new Scene(root, 800, 500);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        // 🖼️ App window setup
        stage.getIcons().add(new Image(getClass().getResourceAsStream("/icons/ticket.png")));
        stage.setTitle("Event Booking System 🎟️");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}




