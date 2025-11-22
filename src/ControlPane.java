import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

//Class for Control pane that sets up the buttons fopr the start, restart, and exit buttons.
public class ControlPane extends HBox {

    private Button startButton;
    private Button restartButton;
    private Button exitButton;

    public ControlPane() {
        startButton = new Button("Start Game");
        restartButton = new Button("Restart");
        exitButton = new Button("Exit");

        this.getChildren().addAll(startButton, restartButton, exitButton);
    }

    public Button getStartButton() {
        return startButton;
    }
    public Button getRestartButton() {
        return restartButton;
    }
    public Button getExitButton() {
        return exitButton;
    }
}