import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;

import java.io.FileInputStream;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class GamePane extends BorderPane {
    private Spaceship spaceShip;
    private ActionPane actionPane;
    private CmdCenter cmdCenter;
    private GameTimer gameTimer;
    private TheHord theHord;
    private StatusPane statusPane;
    private ControlPane controlPane;

    private final Set<KeyCode> activeKeys = new HashSet<>();

    private int shipSpawnCounter = 0;

    public GamePane() {

        actionPane = new ActionPane();
        this.setCenter(actionPane);

        statusPane = new StatusPane();
        this.setTop(statusPane);

        controlPane = new ControlPane();
        this.setBottom(controlPane);

        cmdCenter = new CmdCenter(actionPane);
        actionPane.getChildren().add(cmdCenter);

        spaceShip = new Spaceship(actionPane);
        spaceShip.setActive(true);
        actionPane.getChildren().addAll(spaceShip);

        controlButtonHandler();

        this.setOnKeyPressed(e -> {
            double x = cmdCenter.getX();
            double speed = 10;
            activeKeys.add(e.getCode());

            double cmdCenterWidth = cmdCenter.getBoundsInParent().getWidth();
            double max = actionPane.getPrefWidth() - cmdCenterWidth;

            if (activeKeys.contains(KeyCode.SPACE)) {
                cmdCenter.fireProjectile(actionPane);
            }
            else if (activeKeys.contains(KeyCode.LEFT) && x > 0) {
                cmdCenter.setX(x - speed);
            }
            else if (activeKeys.contains(KeyCode.RIGHT) && x < max) {
                cmdCenter.setX(x + speed);
            }
        });
        this.setOnKeyReleased(event -> activeKeys.remove(event.getCode()));

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateProjectile();
                updateSpaceship();
                collisionProjectileWithSpaceShip();
            }
        };
        timer.start();
    }

    private void controlButtonHandler(){
        controlPane.getStartButton().setOnAction(e -> {
            if (gameTimer == null){
                gameTimer = new GameTimer(this);
            }
            gameTimer.start();
            this.requestFocus();
        });

        controlPane.getRestartButton().setOnAction(e -> {
            if (gameTimer != null){
                gameTimer.stop();
            }

            statusPane.reset();

            cmdCenter.setX(actionPane.getWidth()/ 2);

            spaceShip.setActive(false);
            actionPane.getChildren().remove(spaceShip);
            spaceShip = new  Spaceship(actionPane);
            spaceShip.setActive(false);
            actionPane.getChildren().add(spaceShip);

            shipSpawnCounter = 0;

            gameTimer = new GameTimer(this);
            this.requestFocus();

            Projectile projectile = cmdCenter.getProjectile();
            if (projectile != null) {
                projectile.setActive(false);
                actionPane.getChildren().remove(projectile);
            }
        });

        controlPane.getExitButton().setOnAction(e -> {
           System.exit(0);
        });
    }

    private void collisionProjectileWithSpaceShip() {
        Projectile projectile = cmdCenter.getProjectile();

        if (projectile != null && spaceShip.isActive() && projectile.isActive()){
            if (spaceShip.collisionCheck(projectile)){

                projectile.setActive(false);
                actionPane.getChildren().remove(projectile);

                spaceShip.setActive(false);
                actionPane.getChildren().remove(spaceShip);

                statusPane.addScore(spaceShip.getPointValue());

            }
        }
    }

    private void updateSpaceship() {
        if (spaceShip.isActive()) {
            spaceShip.move();
        }
        else {
            shipSpawnCounter++;
            if (shipSpawnCounter > 300) {
                if (new Random().nextInt(400) == 0){
                    spaceShip.setRandomPointValue();
                    spaceShip.respawn();
                    shipSpawnCounter = 0;
                }
            }
        }
    }


    private void updateProjectile() {
        Projectile p = cmdCenter.getProjectile();
        if (p != null && p.isActive()) {
            p.move();
        }
        else if (p != null && !p.isActive()) {
            actionPane.getChildren().remove(p);
        }
    }

    public void requestFocusForGame(){
        this.requestFocus();
    }

    public void addGameObject(GameObject go){

    }
}
