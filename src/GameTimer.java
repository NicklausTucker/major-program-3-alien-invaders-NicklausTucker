import javafx.animation.AnimationTimer;

public class GameTimer extends AnimationTimer {
    private GamePane gamePane;

    public GameTimer(GamePane gamePane){
        this.gamePane = gamePane;
    }

    @Override
    public void handle(long now) {

    }
}
