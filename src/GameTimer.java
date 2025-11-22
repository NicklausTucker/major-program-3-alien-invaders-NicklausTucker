import javafx.animation.AnimationTimer;

public class GameTimer extends AnimationTimer {
    private GamePane gamePane;

    public GameTimer(GamePane gamePane){
        this.gamePane = gamePane;
    }

    //Game Timer has the handle method which executes methods from the Game Pane class. "long now" is a timestamp for the timer which measures 1,000,000 nanoseconds.
    @Override
    public void handle(long now) {
        gamePane.updateHord();
        gamePane.updateSpaceship();
        gamePane.updateProjectile();
        gamePane.collisionProjectileWithSpaceShip();
    }
}
