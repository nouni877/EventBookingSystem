package eventbooking;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.geometry.Pos;

public class WelcomeView extends Application {

    @Override
    public void start(Stage stage) {
        // 🎟️ Title
        Text title = new Text("Welcome to The Event Booking System");
        title.getStyleClass().add("title");

        // 🌸 Icon / Logo
        Image logo = new Image(getClass().getResourceAsStream("/icons/ticket.png"));
        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(100);
        logoView.setFitHeight(100);
        logoView.getStyleClass().add("icon");

        // 🔘 Button
        Button enterBtn = new Button("Book Now");
        enterBtn.setOnAction(e -> {
            try {
                new Main().start(new Stage());
                stage.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // 🧠 Layout
        VBox layout = new VBox(25, logoView, title, enterBtn);
        layout.setAlignment(Pos.CENTER);

        Scene scene = new Scene(layout, 800, 500);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        // ✨ Fade-in effect
        FadeTransition fade = new FadeTransition(Duration.seconds(2), layout);
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();

        stage.setTitle("Welcome");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
//nadine

