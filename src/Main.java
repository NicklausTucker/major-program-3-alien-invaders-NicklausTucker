import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

//The main class extends the application and establishes the title, scene, and more of the game.
public class Main extends Application {
    @Override
    public void start(Stage gameStage){
        GamePane gamePane = new GamePane();
        Scene scene = new Scene(gamePane);

        gameStage.setTitle("Alien Invaders");
        gameStage.setScene(scene);
        gameStage.show();

        gamePane.requestFocusForGame();
    }

    public static void main(String[] args) {
        launch (args);
    }
}