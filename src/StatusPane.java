import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class StatusPane extends HBox {
    private int score = 0;
    private Label scoreLabel = new Label("Score: " + score);

    public StatusPane() {
        this.getChildren().add(scoreLabel);
    }

    public void addScore(int points) {
        score += points;
        scoreLabel.setText("Score: " + score);
        scoreLabel.setStyle("-fx-font-size: 20");
    }

    public void reset(){
        score = 0;
        scoreLabel.setText("Score: " + score);
    }

}
